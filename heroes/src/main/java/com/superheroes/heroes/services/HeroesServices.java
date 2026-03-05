package com.superheroes.heroes.services;

import com.superheroes.heroes.models.Heroes;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HeroesServices {
    private final List<Heroes> repository = new ArrayList<>();

    public List<Heroes> getHero(){
        return repository;
    }

    public Heroes addHero(Heroes hero){
        repository.add(hero);
        return hero;
    }

    public Heroes removeHero(Heroes hero){
        repository.remove(hero);
        return hero;
    }

}
