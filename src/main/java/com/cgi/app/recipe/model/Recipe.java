package com.cgi.app.recipe.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recipe {

    private String title;
    private String href;
    private List<String> ingredients;
    private String thumbnail;
}
