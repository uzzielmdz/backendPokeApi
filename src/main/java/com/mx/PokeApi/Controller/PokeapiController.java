package com.mx.PokeApi.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.PokeApi.Model.PokemonResponse;
import com.mx.PokeApi.Service.PokemonService;

@RestController
@RequestMapping("/pokemon")
@CrossOrigin(origins = "http://localhost:4200") 
public class PokeapiController {

    private final PokemonService service;

    public PokeapiController(PokemonService service) {
        this.service = service;
    }

    @GetMapping("/{nameOrId}")
    public ResponseEntity<PokemonResponse> getPokemon(@PathVariable("nameOrId") String nameOrId) {
        System.out.println("Buscando Pokémon: " + nameOrId);
        PokemonResponse pokemon = service.getPokemon(nameOrId);
        return ResponseEntity.ok(pokemon);
    }
}
