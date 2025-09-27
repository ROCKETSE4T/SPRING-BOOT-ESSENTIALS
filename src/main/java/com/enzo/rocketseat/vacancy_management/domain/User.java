package com.enzo.rocketseat.vacancy_management.domain;

import java.util.UUID;

public class User {
    private String name;
    private UUID id;


    public User(UUID id, String name){
        this.id = id;
        this.name = name;
    }


    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
