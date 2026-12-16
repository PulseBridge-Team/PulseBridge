const API = '/api';
const $ = (selector) => document.querySelector(selector);
const $$ = (selector) => document.querySelectorAll(selector);
let patientsCache = [];
let doctorsCache = [];
let campsCache = [];

function showMessage(element, message, isError = false) {
  element.textContent = message;
  element.style.color = isError ? '#c04444' : '#27865b';
}

async function api(url, options = {}) {
  const response = await fetch(url, {
    headers: { 'Content-Type': 'application/json', ...(options.headers || {}) },
    ...options
  });
  const contentType = response.headers.get('content-type') || '';
  const body = contentType.includes('application/json') ? await response.json() : await response.text();
  if (!response.ok) throw new Error(body?.detail || body?.message || body?.error || (typeof body === 'string' ? body : 'Request failed'));
  return body;
}

function escapeHtml(value) {
  return String(value ?? '').replace(/[&<>"']/g, char => ({
    '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;'
  }[char]));
}

function navigate(sectionId) {
  $$('.page-section').forEach(section => section.classList.toggle('visible', section.id === sectionId));
  $$('.nav-link').forEach(link => link.classList.toggle('active', link.dataset.target === sectionId));
  const titles = { overview: 'Overview', patients: 'Patients', doctors: 'Doctors', appointments: 'Appointments', camps: 'Community health camps' };
  $('#page-title').textContent = titles[sectionId] || 'PulseBridge';
  if (sectionId === 'patients') loadPatients();
  if (sectionId === 'doctors') loadDoctors();
  if (sectionId === 'appointments') { loadPatients(); loadDoctors(); loadAppointments(); }
  if (sectionId === 'camps') loadCamps();
}

$$('.nav-link').forEach(button => button.addEventListener('click', () => navigate(button.dataset.target)));
$$('[data-jump]').forEach(button => button.addEventListener('click', () => navigate(button.dataset.jump)));

async function loadPatients() {
  try {
    patientsCache = await api(`${API}/patients`);
    $('#patient-count').textContent = patientsCache.length;
    $('#patients-table').innerHTML = patientsCache.length ? patientsCache.map(p =>
      `<tr><td>#${p.id}</td><td>${escapeHtml(p.name)}</td><td>${p.age}</td><td>${escapeHtml(p.phone)}</td></tr>`
    ).join('') : '<tr><td colspan="4">No patients registered yet.</td></tr>';
    $('#appointment-patient').innerHTML = '<option value="">Select patient</option>' + patientsCache.map(p => `<option value="${p.id}">${escapeHtml(p.name)} (#${p.id})</option>`).join('');
  } catch (error) { $('#patients-table').innerHTML = `<tr><td colspan="4">${escapeHtml(error.message)}</td></tr>`; }
}

async function loadDoctors() {
  try {
    doctorsCache = await api(`${API}/doctors`);
    $('#doctor-count').textContent = doctorsCache.length;
    $('#doctor-list').innerHTML = doctorsCache.map(d => `
      <article class="doctor-card"><div class="doctor-avatar">${escapeHtml(d.name.split(' ').map(part => part[0]).join('').slice(0,2))}</div>
      <h3>${escapeHtml(d.name)}</h3><span class="specialty">${escapeHtml(d.specialization)}</span>
      <p>Availability: ${escapeHtml(d.availability)}<br>Contact: ${escapeHtml(d.phone)}</p></article>`).join('') || '<p>No doctors found.</p>';
    $('#appointment-doctor').innerHTML = '<option value="">Select doctor</option>' + doctorsCache.map(d => `<option value="${d.id}">${escapeHtml(d.name)} — ${escapeHtml(d.specialization)}</option>`).join('');
  } catch (error) { $('#doctor-list').textContent = error.message; }
}

async function loadAppointments() {
  try {
    const appointments = await api(`${API}/appointments`);
    $('#appointment-count').textContent = appointments.length;
    $('#appointments-table').innerHTML = appointments.length ? appointments.map(a =>
      `<tr><td>${escapeHtml(a.patient.name)}</td><td>${escapeHtml(a.doctor.name)}</td><td>${escapeHtml(a.appointmentDate)}</td><td><span class="specialty">${escapeHtml(a.status)}</span></td></tr>`
    ).join('') : '<tr><td colspan="4">No appointments booked yet.</td></tr>';
  } catch (error) { $('#appointments-table').innerHTML = `<tr><td colspan="4">${escapeHtml(error.message)}</td></tr>`; }
}

async function loadCamps() {
  try {
    campsCache = await api(`${API}/camps`);
    $('#registration-count').textContent = campsCache.reduce((sum, camp) => sum + camp.registrations, 0);
    $('#camp-list').innerHTML = campsCache.map(camp => `
      <article class="camp-card"><span class="free-tag">FREE · SDG 3</span><h3>${escapeHtml(camp.title)}</h3>
      <p>${escapeHtml(camp.description)}</p><div class="camp-meta">⌖ ${escapeHtml(camp.location)}<br>◷ ${escapeHtml(camp.campDate)}<br>♧ ${camp.registrations} / ${camp.capacity} registrations</div>
      <button class="button button-primary camp-register" data-camp-id="${camp.id}" ${camp.registrations >= camp.capacity ? 'disabled' : ''}>Register patient</button>
      ${currentUser?.role === 'ADMIN' ? `<button class="button button-outline camp-view-registrations" data-camp-id="${camp.id}" data-camp-title="${escapeHtml(camp.title)}">View registrations</button>` : ''}</article>`).join('') || '<p>No camps available currently.</p>';
    $$('.camp-register').forEach(button => button.addEventListener('click', () => registerForCamp(button.dataset.campId)));
    $$('.camp-view-registrations').forEach(button => button.addEventListener('click', () => loadCampRegistrations(button.dataset.campId, button.dataset.campTitle)));
  } catch (error) { $('#camp-list').textContent = error.message; }
}

async function loadCampRegistrations(campId, title) {
  try {
    const registrations = await api(`${API}/camps/${campId}/registrations`);
    $('#camp-registrations-title').textContent = `Registrations: ${title}`;
    $('#camp-registrations-table').innerHTML = registrations.length ? registrations.map(r =>
      `<tr><td>${escapeHtml(r.patient.name)}</td><td>${escapeHtml(r.patient.phone)}</td><td>${escapeHtml(r.patient.email || '—')}</td><td>${escapeHtml(String(r.registeredAt || '').replace('T', ' '))}</td></tr>`
    ).join('') : '<tr><td colspan="4">No registrations for this camp yet.</td></tr>';
    $('#camp-registrations-panel').hidden = false;
    $('#camp-registrations-panel').scrollIntoView({ behavior: 'smooth', block: 'start' });
  } catch (error) { alert(error.message); }
}

async function registerForCamp(campId) {
  if (!patientsCache.length) await loadPatients();
  const patientId = prompt('Enter the patient ID to register for this camp:');
  if (!patientId) return;
  try {
    await api(`${API}/camps/${campId}/register`, { method: 'POST', body: JSON.stringify({ patientId: Number(patientId) }) });
    alert('Registration successful! Thank you for supporting community health.');
    await loadCamps();
  } catch (error) { alert(error.message); }
}

$('#patient-form').addEventListener('submit', async event => {
  event.preventDefault();
  const formElement = event.currentTarget;
  const form = new FormData(formElement);
  const patient = Object.fromEntries(form.entries());
  patient.age = Number(patient.age);
  try {
    const saved = await api(`${API}/patients`, { method: 'POST', body: JSON.stringify(patient) });
    showMessage($('#patient-message'), `Patient registered successfully. Patient ID: ${saved.id}`);
    formElement.reset();
    await loadPatients();
  } catch (error) { showMessage($('#patient-message'), error.message, true); }
});

$('#appointment-form').addEventListener('submit', async event => {
  event.preventDefault();
  const formElement = event.currentTarget;
  const data = Object.fromEntries(new FormData(formElement).entries());
  data.patientId = Number(data.patientId);
  data.doctorId = Number(data.doctorId);
  try {
    await api(`${API}/appointments`, { method: 'POST', body: JSON.stringify(data) });
    showMessage($('#appointment-message'), 'Appointment booked successfully.');
    formElement.reset();
    await loadAppointments();
  } catch (error) { showMessage($('#appointment-message'), error.message, true); }
});

$('#doctor-form').addEventListener('submit', async event => {
  event.preventDefault();
  const formElement = event.currentTarget;
  const doctor = Object.fromEntries(new FormData(formElement).entries());
  doctor.age = Number(doctor.age);
  try {
    const saved = await api(`${API}/doctors`, { method: 'POST', body: JSON.stringify(doctor) });
    showMessage($('#doctor-message'), `Doctor ${saved.name} added successfully.`);
    formElement.reset();
    await loadDoctors();
  } catch (error) { showMessage($('#doctor-message'), error.message, true); }
});

$('#camp-form').addEventListener('submit', async event => {
  event.preventDefault();
  const formElement = event.currentTarget;
  const camp = Object.fromEntries(new FormData(formElement).entries());
  camp.capacity = Number(camp.capacity);
  camp.freeOfCost = true;
  try {
    const saved = await api(`${API}/camps`, { method: 'POST', body: JSON.stringify(camp) });
    showMessage($('#camp-message'), `Health camp "${saved.title}" created successfully.`);
    formElement.reset();
    await loadCamps();
  } catch (error) { showMessage($('#camp-message'), error.message, true); }
});

$('#refresh-patients').addEventListener('click', loadPatients);
$('#refresh-appointments').addEventListener('click', loadAppointments);
$('#report-button').addEventListener('click', async () => {
  const button = $('#report-button');
  button.disabled = true;
  button.textContent = 'Generating...';
  $('#report-output').textContent = 'The report is being generated on a background thread...';
  try {
    const report = await api(`${API}/reports/summary`);
    $('#report-output').textContent = typeof report === 'string' ? report : JSON.stringify(report, null, 2);
  } catch (error) { $('#report-output').textContent = error.message; }
  finally { button.disabled = false; button.textContent = 'Generate report'; }
});

let authMode = 'login';
let currentUser = null;
function setAuthMode(mode) {
  authMode = mode;
  $('#auth-heading').textContent = mode === 'login' ? 'Welcome back' : 'Create your account';
  $('#auth-name-wrap').hidden = mode !== 'signup';
  $('#auth-role-wrap').hidden = mode !== 'signup';
  $('#auth-code-wrap').hidden = mode !== 'signup' || $('#auth-role').value !== 'ADMIN';
  $('#auth-submit').textContent = mode === 'login' ? 'Login' : 'Create account';
  $('#auth-password').autocomplete = mode === 'login' ? 'current-password' : 'new-password';
  $$('.auth-tab').forEach(tab => tab.classList.toggle('active', tab.dataset.authMode === mode));
  $('#auth-message').textContent = '';
}
$$('.auth-tab').forEach(tab => tab.addEventListener('click', () => setAuthMode(tab.dataset.authMode)));
$('#auth-role').addEventListener('change', () => { $('#auth-code-wrap').hidden = $('#auth-role').value !== 'ADMIN'; });
$('#auth-form').addEventListener('submit', async event => {
  event.preventDefault();
  const message = $('#auth-message'); message.textContent = 'Please wait...';
  const payload = { email: $('#auth-email').value.trim(), password: $('#auth-password').value };
  if (authMode === 'signup') {
    payload.fullName = $('#auth-name').value.trim(); payload.role = $('#auth-role').value;
    payload.adminCode = $('#auth-code').value;
  }
  try {
    currentUser = await api(`${API}/auth/${authMode}`, { method: 'POST', body: JSON.stringify(payload) });
    enterPortal();
  } catch (error) { showMessage(message, error.message, true); }
});
function enterPortal() {
  $('#auth-screen').classList.add('hidden');
  $('#signed-in-name').textContent = currentUser.fullName;
  $('#role-pill').textContent = currentUser.role;
  // Users can create their own patient entry for appointment booking; reports are admin-only.
  $$('.admin-only').forEach(element => { element.hidden = currentUser.role !== 'ADMIN'; });
  $('#report-button').disabled = currentUser.role !== 'ADMIN';
  if (currentUser.role !== 'ADMIN') $('#report-output').textContent = 'Report generation is available to administrators.';
  initialise();
}
$('#logout-button').addEventListener('click', async () => {
  try { await api(`${API}/auth/logout`, { method: 'POST' }); } finally { currentUser = null; $('#auth-screen').classList.remove('hidden'); $('#auth-password').value = ''; setAuthMode('login'); }
});
async function initialise() {
  await Promise.all([loadPatients(), loadDoctors(), loadAppointments(), loadCamps()]);
}
async function checkExistingSession() {
  try { currentUser = await api(`${API}/auth/me`); enterPortal(); }
  catch { $('#auth-screen').classList.remove('hidden'); }
}
setAuthMode('login');
checkExistingSession();
