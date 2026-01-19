package com.example.recipetproject.model;
import jakarta.persistence.*;
@Entity
public class Response {

    @Id
    private int id;
    private String content;
    @ManyToOne
    @JoinColumn(name = "recipeId")
    private Recipe recipes;
    @ManyToOne
    @JoinColumn(name = "userId")
    private User1 user;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Recipe getRecipes() {
        return recipes;
    }

    public void setRecipes(Recipe recipes) {
        this.recipes = recipes;
    }

    public User1 getUser() {
        return user;
    }

    public void setUser(User1 user) {
        this.user = user;
    }
}
