package com.taher.recipeapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RecipeController {
    
    @Autowired
    private RecipeService recipeService;
    
    @Autowired
    private MissingIngredientsService missingIngredientsService;
    
    @GetMapping("/recipes")
    public List<Recipe> getAllRecipes() {
        return recipeService.getAllRecipes();
    }
    
    @GetMapping("/recipes/{id}")
    public Recipe getRecipeById(@PathVariable Long id) {
        return recipeService.getRecipeById(id);
    }
    
    @GetMapping("/recipes/search/name")
    public List<Recipe> searchByName(@RequestParam String name) {
        return recipeService.searchByName(name);
    }
    
    @PostMapping("/recipes/{id}/missing-ingredients")
    public MissingIngredientsService.MissingIngredientsResponse getMissingIngredients(
            @PathVariable Long id, 
            @RequestBody List<String> userIngredients) {
        return missingIngredientsService.getMissingIngredients(id, userIngredients);
    }
    
    @PostMapping("/recipes")
    public Recipe createRecipe(@RequestBody Recipe recipe) {
        return recipeService.createRecipe(recipe);
    }
    
    @PutMapping("/recipes/{id}")
    public Recipe updateRecipe(@PathVariable Long id, @RequestBody Recipe recipe) {
        return recipeService.updateRecipe(id, recipe);
    }
    
    @DeleteMapping("/recipes/{id}")
    public void deleteRecipe(@PathVariable Long id) {
        recipeService.deleteRecipe(id);
    }
    
    @PostMapping("/recipes/{id}/ingredients")
    public Recipe addIngredientToRecipe(@PathVariable Long id, @RequestBody RecipeIngredient ingredient) {
        return recipeService.addIngredientToRecipe(id, ingredient);
    }
}