package com.example.lr2_1;

public class Recipe {
    int titleResId;
    int ingredientsResId;
    int stepsResId;
    String category;
    String cuisine;

    public Recipe(int titleResId, int ingredientsResId, int stepsResId, String category, String cuisine) {
        this.titleResId = titleResId;
        this.ingredientsResId = ingredientsResId;
        this.stepsResId = stepsResId;
        this.category = category;
        this.cuisine = cuisine;
    }
}
