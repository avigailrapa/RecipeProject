package com.example.recipetproject.Repository;

import com.example.recipetproject.model.Ingredients;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredientsRepository extends JpaRepository<Ingredients,Integer> {
}
