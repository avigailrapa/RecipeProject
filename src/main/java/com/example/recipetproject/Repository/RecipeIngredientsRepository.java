package com.example.recipetproject.Repository;

import com.example.recipetproject.model.RecipeIngredients;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipeIngredientsRepository extends JpaRepository<RecipeIngredients,Integer> {
}
