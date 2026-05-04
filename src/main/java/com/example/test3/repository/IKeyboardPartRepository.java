package com.example.test3.repository;

import com.example.test3.model.KeyboardPart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface IKeyboardPartRepository extends JpaRepository<KeyboardPart, Long> {
}
