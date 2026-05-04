package com.example.test3.service;

import com.example.test3.model.KeyboardPart;

import java.util.List;
import java.util.Optional;

public interface IKeyboardPartService {
    List<KeyboardPart> findAll();
    void save(KeyboardPart keyboardPart);
    void deleteById(Long id);
    Optional<KeyboardPart> findById(Long id);
}
