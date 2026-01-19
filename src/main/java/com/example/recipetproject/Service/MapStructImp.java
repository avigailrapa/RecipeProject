package com.example.recipetproject.Service;
import com.example.recipetproject.Dto.*;
import com.example.recipetproject.model.*;
import org.mapstruct.Mapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Mapper(componentModel = "spring")
public interface MapStructImp {
    List<CategoryDto> toCategoryDto(List<Category> all);
    CategoryDto toCategoryDto(Category category);
    Category toCategory(CategoryDto categoryDto);
    List<Category> toCategories(List<CategoryDto> all);

    List<IngredientsDto> toIngredientsDto(List<Ingredients> all);
    IngredientsDto toIngredientsDto(Ingredients ingredients);
    Ingredients toIngredients(IngredientsDto ingredientsDto);
    List<Ingredients> toIngredients(List<IngredientsDto> all);

    List<RecipeDto> toRecipeDto (List<Recipe> all);
    default RecipeDto toRecipeDto(Recipe recipe) throws IOException {
        RecipeDto recipeDto=new RecipeDto();
        recipeDto.setId(recipe.getId());
        recipeDto.setDescription(recipe.getDescription());
        recipeDto.setName(recipe.getName());
        recipeDto.setLevel(recipe.getLevel());
        recipeDto.setCategoryId(recipe.getCategory());
        if(recipe.getImg()!=null)
        {
            String dir=System.getProperty("user.dir")+"\\images\\";
            Path fileUrl= Paths.get(dir+recipe.getImg());
            byte []arr= Files.readAllBytes(fileUrl);
            recipeDto.setArrImage(arr);
        }
        return  recipeDto;
    }
    default Recipe toRecipe(RecipeDto recipeDto)
    {
        Recipe recipe=new Recipe();
        recipe.setId(recipeDto.getId());
        recipe.setDescription(recipeDto.getDescription());
        recipe.setName(recipeDto.getName());
        recipe.setLevel(recipeDto.getLevel());
        recipe.setCategory(recipeDto.getCategoryId());
        //המרה עם הביטים
        return recipe;
    }
    List<Recipe> toRecipe (List<RecipeDto> all);

    List<RecipeIngredientsDto> toRecipeIngredientsDto(List<RecipeIngredients> all);
    RecipeIngredientsDto toRecipeIngredientsDto(RecipeIngredients recipeIngredients);
    RecipeIngredients toRecipeIngredients(RecipeIngredientsDto recipeIngredientsDto);
    List<RecipeIngredients> toRecipeIngredients(List<RecipeIngredientsDto> all);

    List<ResponseDto> toResponseDto(List<Response> all);
    ResponseDto toResponseDto(Response response);
    Response toResponse(ResponseDto responseDto);
    List<Response> toResponse(List<ResponseDto> all);

    List<UserDto> toUserDto(List<User1> all);
    UserDto toUserDto(User1 user);
    User1 toUser(UserDto userDto);
    List<User1> toUser(List<UserDto>all);


}
