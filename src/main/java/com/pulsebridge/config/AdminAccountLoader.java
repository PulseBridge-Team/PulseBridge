package com.pulsebridge.config;
import com.pulsebridge.model.UserAccount;
import com.pulsebridge.repository.UserAccountRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration public class AdminAccountLoader {
 @Bean CommandLineRunner createDefaultAdmin(UserAccountRepository repo, PasswordEncoder encoder, @Value("${pulsebridge.admin-email:admin@pulsebridge.local}") String email, @Value("${pulsebridge.admin-password:ChangeMe123!}") String password){ return args -> { if(!repo.existsByEmailIgnoreCase(email)) repo.save(new UserAccount("PulseBridge Administrator",email,encoder.encode(password),"ADMIN")); }; }
}
