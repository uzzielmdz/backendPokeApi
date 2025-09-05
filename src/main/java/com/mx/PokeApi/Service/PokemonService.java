package com.mx.PokeApi.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mx.PokeApi.Model.PokemonResponse;

@Service
public class PokemonService {

    private final String BASE_URL = "https://pokeapi.co/api/v2/pokemon/";

    public PokemonResponse getPokemon(String nameOrId) {
        RestTemplate restTemplate = new RestTemplate();

        // Obtenemos toda la respuesta como un Map genérico
        Map<String, Object> response = restTemplate.getForObject(BASE_URL + nameOrId, Map.class);

        PokemonResponse pokemon = new PokemonResponse();

        // ID y nombre
        pokemon.setId((Integer) response.get("id"));
        pokemon.setName((String) response.get("name"));

        // Sprite principal
        Map<String, Object> sprites = (Map<String, Object>) response.get("sprites");
        pokemon.setSprite((String) sprites.get("front_default"));

        // Tipos
        List<Map<String, Object>> typesList = (List<Map<String, Object>>) response.get("types");
        List<String> types = new ArrayList<>();
        for (Map<String, Object> t : typesList) {
            Map<String, Object> typeObj = (Map<String, Object>) t.get("type");
            types.add((String) typeObj.get("name"));
        }
        pokemon.setTypes(types);

        // Habilidades
        List<Map<String, Object>> abilitiesList = (List<Map<String, Object>>) response.get("abilities");
        List<String> habilidades = new ArrayList<>();
        for (Map<String, Object> a : abilitiesList) {
            Map<String, Object> abilityObj = (Map<String, Object>) a.get("ability");
            habilidades.add((String) abilityObj.get("name"));
        }
        pokemon.setHabilidades(habilidades);

        // Ataques (moves)  solo tomamos algunos para no devolver miles
        List<Map<String, Object>> movesList = (List<Map<String, Object>>) response.get("moves");
        List<String> ataques = new ArrayList<>();
        for (int i = 0; i < Math.min(4, movesList.size()); i++) { // máx 4 ataques
            Map<String, Object> moveObj = (Map<String, Object>) movesList.get(i).get("move");
            ataques.add((String) moveObj.get("name"));
        }
        pokemon.setAtaques(ataques);

     // Estadísticas (stats)
        List<Map<String, Object>> statsList = (List<Map<String, Object>>) response.get("stats");
        Map<String, Integer> estadisticas = new HashMap<>();
        for (Map<String, Object> s : statsList) {
            Map<String, Object> statObj = (Map<String, Object>) s.get("stat");
            String statName = (String) statObj.get("name");

            Number baseStatNum = (Number) s.get("base_stat");
            Integer baseStat = baseStatNum.intValue();

            estadisticas.put(statName, baseStat);
        }
        pokemon.setEstadistias(estadisticas);

        return pokemon;
    }
}

