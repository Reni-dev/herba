package com.example.view;

import java.util.List;

import com.example.model.Herba;

public class MainView {
    public void showHerbs(List<Herba> herbaList) {
        System.out.println("----------------------");
        System.err.printf("%-5s %-10s \n", "Id", "Név");
        System.out.println("--------------------\n");
        herbaList.forEach((product) -> {            
            System.out.printf("%-5d %-10s\n", 
            product.getId(),
            product.getName()
            );
        });
    }
}
