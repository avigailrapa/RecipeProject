package com.example.recipetproject.Controller;
import com.example.recipetproject.Dto.RecipeDto;
import com.example.recipetproject.Repository.RecipeRepository;
import com.example.recipetproject.Service.MapStructImp;
import com.example.recipetproject.model.Recipe;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("api/recipe")
public class RecipeController {
private final RecipeRepository recipeRepository;
private final MapStructImp mapStructImp;
private String directory=System.getProperty("user.dir")+"\\images\\";

    public RecipeController(RecipeRepository recipeRepository,MapStructImp mapStructImp) throws IOException {
        this.recipeRepository = recipeRepository;
        this.mapStructImp=mapStructImp;
    }
  @GetMapping("/getALL")
  public List<Recipe> getAll()
  {
        return recipeRepository.findAll();
  }
  @GetMapping("/getALLDto")
  public List<RecipeDto> getAllDto()
    {
        return mapStructImp.toRecipeDto(recipeRepository.findAll());
    }
  @PostMapping("/post")
  public Recipe addRecipe(@RequestBody Recipe recipe)
  {
     Recipe newRecipe=recipeRepository.save(recipe);
      return newRecipe;
  }
  @PostMapping("/postDto")
  public ResponseEntity addRecipeDto(@RequestPart("file")MultipartFile file , @RequestPart ("recipe") RecipeDto recipeDto) throws IOException {

        String dir = directory + file.getOriginalFilename();
        Path path = Paths.get(dir);
        Files.write(path, file.getBytes());
        Recipe recipe1 = mapStructImp.toRecipe(recipeDto);
        recipe1.setImg(file.getOriginalFilename());
        RecipeDto recipeDto1 = mapStructImp.toRecipeDto(recipeRepository.save(recipe1));
        return new ResponseEntity(recipeDto1, HttpStatus.CREATED);
}


}
