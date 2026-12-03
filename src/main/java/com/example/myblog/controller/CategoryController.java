package com.example.myblog.controller;
import com.example.myblog.entity.Category;
import com.example.myblog.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.myblog.common.Result;
@RestController
@RequestMapping("/categories")

public class CategoryController {
    @Autowired
    private CategoryRepository categoryRepository;
    @GetMapping
    public Result<List<Category>>getAll(){
        List<Category>list =categoryRepository.findAll();
        return Result.success(list);
    }
    @PostMapping
    public Result<Category> create(@RequestBody Category category){
        return Result.success(categoryRepository.save(category));
    }

}
