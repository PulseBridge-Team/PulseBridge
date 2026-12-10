package com.pulsebridge.service;

import java.util.List;

public interface RecordService<T> {
    T save(T record);
    List<T> findAll();
}
