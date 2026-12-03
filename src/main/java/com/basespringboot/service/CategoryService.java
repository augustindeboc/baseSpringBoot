package com.basespringboot.service;

import com.basespringboot.dto.CategoryDto;
import com.basespringboot.entity.Category;
import java.util.List;

public interface CategoryService {
    Category save(CategoryDto categoryDto);
    List<Category> findAll();
}
