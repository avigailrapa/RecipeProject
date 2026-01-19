package com.example.recipetproject.model;
import jakarta.persistence.*;
import java.util.List;
@Entity
public class Recipe {

    @Id
    @GeneratedValue
    private int id;
    private String name;
    @ManyToOne
    @JoinColumn(name = "categoryId")
    private Category category;
    private String img;
    private String description;
    @Enumerated(EnumType.STRING)
    private Elevel level;
    @OneToMany
    private List<RecipeIngredients> recipeIngredientsList;
    @OneToMany
    private List<Response> responseList;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCategory() {
        return category.getId();
    }

    public void setCategory(int categoryId) {

        this.category = new Category();
        this.category.setId(categoryId);
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<RecipeIngredients> getRecipeIngredientsList() {
        return recipeIngredientsList;
    }

    public void setRecipeIngredientsList(List<RecipeIngredients> recipeIngredientsList) {
        this.recipeIngredientsList = recipeIngredientsList;
    }

    public List<Response> getResponseList() {
        return responseList;
    }

    public void setResponseList(List<Response> responseList) {
        this.responseList = responseList;
    }

    public Elevel getLevel() {
        return  level;
    }

    public void setLevel(Elevel level) {
        this.level = level;
    }
}

