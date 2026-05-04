package com.example.test3.service.impl;

import com.example.test3.model.KeyboardPart;
import com.example.test3.repository.IKeyboardPartRepository;
import com.example.test3.service.IKeyboardPartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class KeyboardPartServiceImpl implements IKeyboardPartService {
    private final IKeyboardPartRepository keyboardPartRepository;

    @Override
    public List<KeyboardPart> findAll() {
        return keyboardPartRepository.findAll();
    }

    @Override
    public void save(KeyboardPart keyboardPart) {
        keyboardPartRepository.save(keyboardPart);
    }

    @Override
    public void deleteById(Long id) {
        keyboardPartRepository.deleteById(id);
    }

    @Override
    public Optional<KeyboardPart> findById(Long id) {
        return keyboardPartRepository.findById(id);
    }
}
