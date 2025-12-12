package com.example.eCom_basic.controller;

import com.example.eCom_basic.model.Category;
import com.example.eCom_basic.service.CategoryService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class CategoryController {
@Autowired
private  CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/api/public/category")
    public ResponseEntity<List<Category>> getAllCategory(){
       List<Category> cat = categoryService.getAllCategory();

       return new ResponseEntity<>(cat,HttpStatus.OK);
    }

    @PostMapping("/api/public/category")
    public ResponseEntity<String> createCategory(@RequestBody Category category){


        categoryService.addCategory(category);

        return new ResponseEntity<>("category added",HttpStatus.CREATED);
    }
    @DeleteMapping("/api/admin/category/{catId}")
    public ResponseEntity<String> deleteCat(@PathVariable int catId){
        try{
            String status = categoryService.deleteCategory(catId);
            return new ResponseEntity<>(status, HttpStatus.OK);
        }catch(ResponseStatusException e){

            return new ResponseEntity<>(e.getReason(),e.getStatusCode());
        }

    }

    @PutMapping("/api/admin/updateCategory/{catId}")
    public ResponseEntity<String> updateCategory(@RequestBody Category category,@PathVariable int catId){

        try{
            String msg = categoryService.updateCategory(category,catId);

            return new ResponseEntity<>(msg,HttpStatus.OK);
        }catch(ResponseStatusException e){

            return new ResponseEntity<>(e.getReason(),e.getStatusCode());
        }

    }


}
