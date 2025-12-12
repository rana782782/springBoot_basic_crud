package com.example.eCom_basic.service;

import com.example.eCom_basic.model.Category;

import java.util.List;

public interface CategoryService {
      String deleteCategory(int catId) ;


    List<Category> getAllCategory();

    void addCategory(Category category);

    String updateCategory(Category category, int catId);
}
