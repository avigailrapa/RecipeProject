package com.example.recipetproject.Dto;
import com.example.recipetproject.model.Elevel;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class RecipeDto {

    private int id;
    private String name;
    private int categoryId;
    private  String description;
    @Enumerated(EnumType.STRING)
    private Elevel level;
    private byte [] arrImage;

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

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Elevel getLevel() {
        return level;
    }

    public void setLevel(Elevel level) {
        this.level = level;
    }

    public byte[] getArrImage() {
        return arrImage;
    }

    public void setArrImage(byte[] arrImage) {
        this.arrImage = arrImage;
    }

}
