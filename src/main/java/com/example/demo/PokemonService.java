package com.example.demo;


import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PokemonService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Cacheable(value = "pokemon", key = "#name")
    public Object getPokemon(String name) {

        String url = "https://pokeapi.co/api/v2/pokemon/" + name;

        return restTemplate.getForObject(url, Object.class);
    }
}