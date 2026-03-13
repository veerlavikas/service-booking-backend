package com.example.auth.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.auth.model.Category;
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
