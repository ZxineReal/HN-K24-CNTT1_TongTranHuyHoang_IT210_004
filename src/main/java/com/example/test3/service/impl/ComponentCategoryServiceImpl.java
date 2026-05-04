package com.example.test3.service.impl;

import com.example.test3.model.ComponentCategory;
import com.example.test3.repository.IComponentCategoryRepository;
import com.example.test3.service.IComponentCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ComponentCategoryServiceImpl implements IComponentCategoryService {
    private final IComponentCategoryRepository componentCategoryRepository;

    @Override
    public List<ComponentCategory> findAll() {
        return componentCategoryRepository.findAll();
    }

    @Override
    public void save(ComponentCategory componentCategory) {
        componentCategoryRepository.save(componentCategory);
    }

    @Override
    public void deleteById(Long id) {
        componentCategoryRepository.deleteById(id);
    }

    @Override
    public Optional<ComponentCategory> findById(Long id) {
        return componentCategoryRepository.findById(id);
    }
}
