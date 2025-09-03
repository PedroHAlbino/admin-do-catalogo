package com.albinos.catalogo.application;

import com.albinos.catalogo.domain.category.Category;

public class UseCase {

    public Category execute() {
        return Category.newCategory("Filmes", "Categoria de filmes", true);

    }
}