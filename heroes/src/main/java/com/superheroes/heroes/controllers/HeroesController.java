package com.superheroes.heroes.controllers;

import com.superheroes.heroes.models.Heroes;
import com.superheroes.heroes.services.HeroesServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HeroesController {
    private final Logger log = LoggerFactory.getLogger(getClass());
    @Autowired
    private HeroesServices service;

    @GetMapping("/")
    public String healthCheck() {
        return "Server Ligado";
    }

    @GetMapping("/heroes")
    public List<Heroes> getHero(){
        log.info("Listando todos os heroís");
        return service.getHero();
    }

    @PostMapping("/heroes")
    @ResponseStatus(code = HttpStatus.CREATED)
    public Heroes addHero(@RequestBody Heroes hero){
        log.info("Cadastrando heroi...");
        return service.addHero(hero);
    }

    @DeleteMapping("/heroes")
    @ResponseStatus(code = HttpStatus.ACCEPTED)
    public Heroes removeHero(@RequestBody Heroes hero){
        log.info("Removendo heroi...");
        return service.removeHero(hero);
    }
}
