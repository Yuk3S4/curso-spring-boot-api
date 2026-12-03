package com.gestion.eventos.api.service;

import com.gestion.eventos.api.domain.Category;

import java.util.List;

public interface ICategoryService {
    List<Category> findAll();
    Category findById(Long id);
    Category save(Category event);
    Category update(Long id, Category event);
    void deleteById(Long id);
}
