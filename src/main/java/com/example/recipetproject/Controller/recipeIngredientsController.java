package com.example.recipetproject.Controller;
import com.example.recipetproject.Dto.IngredientsDto;
import com.example.recipetproject.Dto.RecipeIngredientsDto;
import com.example.recipetproject.Repository.RecipeIngredientsRepository;
import com.example.recipetproject.Service.MapStructImp;
import com.example.recipetproject.model.RecipeIngredients;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/recipeIngredients")
public class recipeIngredientsController {
    private final RecipeIngredientsRepository recipeIngredientsRepository;
    private final MapStructImp mapStructImp;

    public recipeIngredientsController(RecipeIngredientsRepository recipeIngredientsRepository, MapStructImp mapStructImp) {
        this.recipeIngredientsRepository = recipeIngredientsRepository;
        this.mapStructImp = mapStructImp;
    }
  @GetMapping("/getALL")
  public List<RecipeIngredients> getAll()
 {
      return recipeIngredientsRepository.findAll();
}
  @GetMapping("/getALLDto")
  public List<RecipeIngredientsDto> getAllDto()
  {
        return mapStructImp.toRecipeIngredientsDto(recipeIngredientsRepository.findAll());
  }
 @PostMapping("/post")
 public RecipeIngredients addrecipeIngredients(@RequestBody RecipeIngredients recipeIngredients1)
 {
      RecipeIngredients newrecipeIngredients=recipeIngredientsRepository.save(recipeIngredients1);
    return newrecipeIngredients;
 }
 @PostMapping("/postDto")
 public RecipeIngredientsDto addRecipeIngredientsDto(@RequestBody RecipeIngredientsDto dto) {
        RecipeIngredients entity = mapStructImp.toRecipeIngredients(dto);
        RecipeIngredients saved = recipeIngredientsRepository.save(entity);
        return mapStructImp.toRecipeIngredientsDto(saved);
 }

}
