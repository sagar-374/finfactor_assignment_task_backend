package com.example.demo;

import com.example.demo.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pokemon")

@CrossOrigin(origins = "*")
public class PokemonController {

    @Autowired
    private PokemonService service;

    @GetMapping("/{name}")
    public ResponseEntity<?> getPokemon(@PathVariable String name) {
        try {
            Object data = service.getPokemon(name.toLowerCase());
            return ResponseEntity.ok(data);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Pokemon not found");
        }
    }
}