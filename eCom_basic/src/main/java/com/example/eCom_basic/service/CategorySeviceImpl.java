package com.example.eCom_basic.service;

import com.example.eCom_basic.model.Category;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
@Service
public class CategorySeviceImpl implements CategoryService{
    List<Category> categories = new ArrayList<>();
    private int idx = 1;

    @Override
    public String deleteCategory(int catId) {

        Category req = categories.stream().filter(c->c.getCategoryId()==catId).findFirst().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource not found"));


        categories.remove(req);

        return "sucessfully deleted id "+req.getCategoryId();
    }

    @Override
    public List<Category> getAllCategory() {
        return categories;
    }

    @Override
    public void addCategory(Category category) {
        category.setCategoryId(idx++);
        categories.add(category);
    }

    @Override
    public String updateCategory(Category category, int catId) {
       Category req = categories.stream().filter(c->c.getCategoryId() == catId).findFirst().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"category not found"));

       req.setCategoryName(category.getCategoryName());
       return "category updated successfully "+catId;
    }


}
