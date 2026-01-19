package com.example.recipetproject.Controller;
import com.example.recipetproject.Dto.CategoryDto;
import com.example.recipetproject.Repository.CategoryRepository;
import com.example.recipetproject.Service.MapStructImp;
import com.example.recipetproject.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    @Autowired
    private final CategoryRepository categoryRepository;
    @Autowired
    private final MapStructImp mapStructImp;
    public CategoryController(CategoryRepository categoryRepository,MapStructImp mapStructImp) {
        this.categoryRepository = categoryRepository;
        this.mapStructImp=mapStructImp;
    }
    @GetMapping("/getAll")
    public List<Category> getAll()
    {
        return categoryRepository.findAll();
    }
    @GetMapping("/getDto")
    public List<CategoryDto> getAllDto()
    {
        return mapStructImp.toCategoryDto(categoryRepository.findAll());
    }
    @PostMapping("/add")
    public Category addCategory(@RequestBody Category category)
    {
        Category newCategory=categoryRepository.save(category);
        return newCategory;
    }
    @PostMapping("/addDto")
    public CategoryDto addCategoryDto(@RequestBody CategoryDto categoryDto) {
        Category category = mapStructImp.toCategory(categoryDto);
        Category savedCategory = categoryRepository.save(category);
        return mapStructImp.toCategoryDto(savedCategory);
    }



}
