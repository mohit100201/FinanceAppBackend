package com.example.demo.controller;


import com.example.demo.dto.CategoryDTO;
import com.example.demo.dto.TransactionDTO;
import com.example.demo.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/category")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    @CrossOrigin(origins = "http://localhost:3000")
    public ResponseEntity<CategoryDTO> createCategory(

            @RequestBody @Validated CategoryDTO categoryDTO
    ){
        CategoryDTO createdCategory=categoryService.createCategory(categoryDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);



    }

    @GetMapping(path = "/{id}")
    @CrossOrigin(origins = "http://localhost:3000")
    public List<CategoryDTO> allCategoryOfUser(@PathVariable("id") long userId){

        return categoryService.findAllCategory(userId);


    }


}
