package com.example.test3.service;

import com.example.test3.model.ComponentCategory;

import java.util.List;
import java.util.Optional;

public interface IComponentCategoryService {
    List<ComponentCategory> findAll();
    void save(ComponentCategory componentCategory);
    void deleteById(Long id);
    Optional<ComponentCategory> findById(Long id);
}
