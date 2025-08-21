package com.moulik.mk_recipes.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RecipeController {

    @GetMapping("/recipes")
    public String getAllRecipes() {
        return "Here are the Recipes!!";

    }
}
