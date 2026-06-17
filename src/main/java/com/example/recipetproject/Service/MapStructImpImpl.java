package com.example.recipetproject.Service;

import com.example.recipetproject.Dto.CategoryDto;
import com.example.recipetproject.Dto.IngredientsDto;
import com.example.recipetproject.Dto.RecipeDto;
import com.example.recipetproject.Dto.RecipeIngredientsDto;
import com.example.recipetproject.Dto.ResponseDto;
import com.example.recipetproject.Dto.UserDto;
import com.example.recipetproject.model.Category;
import com.example.recipetproject.model.Ingredients;
import com.example.recipetproject.model.Recipe;
import com.example.recipetproject.model.RecipeIngredients;
import com.example.recipetproject.model.Response;
import com.example.recipetproject.model.User1;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class MapStructImpImpl implements MapStructImp {

    @Override
    public List<CategoryDto> toCategoryDto(List<Category> all) {
        return all.stream().map(this::toCategoryDto).toList();
    }

    @Override
    public CategoryDto toCategoryDto(Category category) {
        CategoryDto dto = new CategoryDto();
        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }

    @Override
    public Category toCategory(CategoryDto categoryDto) {
        Category category = new Category();
        category.setId(categoryDto.getId());
        category.setName(categoryDto.getName());
        return category;
    }

    @Override
    public List<Category> toCategories(List<CategoryDto> all) {
        return all.stream().map(this::toCategory).toList();
    }

    @Override
    public List<IngredientsDto> toIngredientsDto(List<Ingredients> all) {
        return all.stream().map(this::toIngredientsDto).toList();
    }

    @Override
    public IngredientsDto toIngredientsDto(Ingredients ingredients) {
        IngredientsDto dto = new IngredientsDto();
        dto.setId(ingredients.getId());
        dto.setName(ingredients.getName());
        dto.setAmount(ingredients.getAmount());
        return dto;
    }

    @Override
    public Ingredients toIngredients(IngredientsDto ingredientsDto) {
        Ingredients ingredients = new Ingredients();
        ingredients.setId(ingredientsDto.getId());
        ingredients.setName(ingredientsDto.getName());
        ingredients.setAmount(ingredientsDto.getAmount());
        return ingredients;
    }

    @Override
    public List<Ingredients> toIngredients(List<IngredientsDto> all) {
        return all.stream().map(this::toIngredients).toList();
    }

    @Override
    public List<RecipeDto> toRecipeDto(List<Recipe> all) {
        return all.stream().map(recipe -> {
            try {
                return toRecipeDto(recipe);
            } catch (IOException e) {
                throw new IllegalStateException("Could not read recipe image", e);
            }
        }).toList();
    }

    @Override
    public List<Recipe> toRecipe(List<RecipeDto> all) {
        return all.stream().map(this::toRecipe).toList();
    }

    @Override
    public List<RecipeIngredientsDto> toRecipeIngredientsDto(List<RecipeIngredients> all) {
        return all.stream().map(this::toRecipeIngredientsDto).toList();
    }

    @Override
    public RecipeIngredientsDto toRecipeIngredientsDto(RecipeIngredients recipeIngredients) {
        RecipeIngredientsDto dto = new RecipeIngredientsDto();
        dto.setId(recipeIngredients.getId());
        if (recipeIngredients.getRecipe() != null) {
            dto.setRecipeId(recipeIngredients.getRecipe().getId());
        }
        if (recipeIngredients.getIngredients() != null) {
            dto.setIngredientsId(recipeIngredients.getIngredients().getId());
        }
        return dto;
    }

    @Override
    public RecipeIngredients toRecipeIngredients(RecipeIngredientsDto recipeIngredientsDto) {
        RecipeIngredients recipeIngredients = new RecipeIngredients();
        recipeIngredients.setId(recipeIngredientsDto.getId());

        Recipe recipe = new Recipe();
        recipe.setId(recipeIngredientsDto.getRecipeId());
        recipeIngredients.setRecipe(recipe);

        Ingredients ingredients = new Ingredients();
        ingredients.setId(recipeIngredientsDto.getIngredientsId());
        recipeIngredients.setIngredients(ingredients);

        return recipeIngredients;
    }

    @Override
    public List<RecipeIngredients> toRecipeIngredients(List<RecipeIngredientsDto> all) {
        return all.stream().map(this::toRecipeIngredients).toList();
    }

    @Override
    public List<ResponseDto> toResponseDto(List<Response> all) {
        return all.stream().map(this::toResponseDto).toList();
    }

    @Override
    public ResponseDto toResponseDto(Response response) {
        ResponseDto dto = new ResponseDto();
        dto.setId(response.getId());
        dto.setContent(response.getContent());
        if (response.getRecipes() != null) {
            dto.setRecipeId(response.getRecipes().getId());
        }
        if (response.getUser() != null) {
            dto.setUserId(response.getUser().getId());
        }
        return dto;
    }

    @Override
    public Response toResponse(ResponseDto responseDto) {
        Response response = new Response();
        response.setId(responseDto.getId());
        response.setContent(responseDto.getContent());

        Recipe recipe = new Recipe();
        recipe.setId(responseDto.getRecipeId());
        response.setRecipes(recipe);

        User1 user = new User1();
        user.setId(responseDto.getUserId());
        response.setUser(user);

        return response;
    }

    @Override
    public List<Response> toResponse(List<ResponseDto> all) {
        return all.stream().map(this::toResponse).toList();
    }

    @Override
    public List<UserDto> toUserDto(List<User1> all) {
        return all.stream().map(this::toUserDto).toList();
    }

    @Override
    public UserDto toUserDto(User1 user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        return dto;
    }

    @Override
    public User1 toUser(UserDto userDto) {
        User1 user = new User1();
        user.setId(userDto.getId());
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        return user;
    }

    @Override
    public List<User1> toUser(List<UserDto> all) {
        return all.stream().map(this::toUser).toList();
    }
}
