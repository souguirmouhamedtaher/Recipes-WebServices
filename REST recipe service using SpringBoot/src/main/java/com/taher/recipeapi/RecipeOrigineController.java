package com.taher.recipeapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/origines")
public class RecipeOrigineController {
    
    @Autowired
    private RecipeOrigineService recipeOrigineService;
    
    // Get all recipe origines
    @GetMapping
    public List<RecipeOrigine> getAllRecipeOrigines() {
        return recipeOrigineService.getAllRecipeOrigines();
    }
    
    // Get origine by ID
    @GetMapping("/{id}")
    public RecipeOrigine getOrigineById(@PathVariable Long id) {
        return recipeOrigineService.getOrigineById(id);
    }
    
    // Get origine by recipe ID
    @GetMapping("/recipe/{recipeId}")
    public RecipeOrigine getOrigineByRecipeId(@PathVariable Long recipeId) {
        return recipeOrigineService.getOrigineByRecipeId(recipeId);
    }
    
    // Get all recipes with a specific origine/cuisine
    @GetMapping("/cuisine/{origine}")
    public List<RecipeOrigine> getRecipesByOrigine(@PathVariable String origine) {
        return recipeOrigineService.getRecipesByOrigine(origine);
    }
    
    // Get all distinct cuisines
    @GetMapping("/cuisines")
    public List<String> getAllCuisines() {
        return recipeOrigineService.getAllCuisines();
    }
    
    // Create/assign origine to a recipe
    @PostMapping("/recipe/{recipeId}")
    @ResponseStatus(HttpStatus.CREATED)
    public RecipeOrigine createRecipeOrigine(@PathVariable Long recipeId, @RequestBody RecipeOrigine recipeOrigine) {
        return recipeOrigineService.createRecipeOrigine(recipeId, recipeOrigine);
    }
    
    // Update recipe origine
    @PutMapping("/{id}")
    public RecipeOrigine updateRecipeOrigine(@PathVariable Long id, @RequestBody RecipeOrigine recipeOrigine) {
        return recipeOrigineService.updateRecipeOrigine(id, recipeOrigine);
    }
    
    // Delete recipe origine
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRecipeOrigine(@PathVariable Long id) {
        recipeOrigineService.deleteRecipeOrigine(id);
    }
}
