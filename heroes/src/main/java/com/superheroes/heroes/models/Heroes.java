package com.superheroes.heroes.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Heroes {
    private long id;
    private String  name;
    private String superPower;
    private int level;
    private Boolean isAlive;
}
