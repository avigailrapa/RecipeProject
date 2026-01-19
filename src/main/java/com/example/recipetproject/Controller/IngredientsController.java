package com.example.recipetproject.Controller;
import com.example.recipetproject.Dto.IngredientsDto;
import com.example.recipetproject.Repository.IngredientsRepository;
import com.example.recipetproject.Service.MapStructImp;
import com.example.recipetproject.model.Ingredients;
import org.springframework.web.bind.annotation.*;
import javax.swing.plaf.PanelUI;
import java.util.List;

@RestController
@RequestMapping("api/ingredients")
public class IngredientsController {
    private final IngredientsRepository ingredientsRepository;
    private final MapStructImp mapStructImp;

  public IngredientsController(IngredientsRepository ingredientsRepository,MapStructImp mapStructImp)
  {
    this.mapStructImp=mapStructImp;
    this.ingredientsRepository = ingredientsRepository;
  }
  @GetMapping("/getAll")
  public List<Ingredients> getAll()
  {
    return ingredientsRepository.findAll();
  }
  @GetMapping("/getDto")
  public List<IngredientsDto> getAllDto()
  {
      return mapStructImp.toIngredientsDto(ingredientsRepository.findAll());
  }
  @PostMapping("/add")
  public Ingredients addIngredients(@RequestBody Ingredients ingredients)
 {
     Ingredients newIngredients=ingredientsRepository.save(ingredients);
     return newIngredients;
 }
 @PostMapping("/addDto")
 public IngredientsDto addIngredientsDto(@RequestBody IngredientsDto ingredientsDto) {
 Ingredients ingredients = mapStructImp.toIngredients(ingredientsDto);
 Ingredients saved = ingredientsRepository.save(ingredients);
 return mapStructImp.toIngredientsDto(saved);
 }


}
