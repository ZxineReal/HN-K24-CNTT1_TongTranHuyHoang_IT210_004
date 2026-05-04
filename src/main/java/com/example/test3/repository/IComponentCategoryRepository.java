package com.example.test3.repository;

import com.example.test3.model.ComponentCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IComponentCategoryRepository extends JpaRepository<ComponentCategory, Long> {
}
