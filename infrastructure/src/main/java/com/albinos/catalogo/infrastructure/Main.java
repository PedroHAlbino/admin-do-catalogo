package com.albinos.catalogo.infrastructure;

import com.albinos.catalogo.application.UseCase;
import org.w3c.dom.ls.LSOutput;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        System.out.println(new UseCase().execute());

    }


}