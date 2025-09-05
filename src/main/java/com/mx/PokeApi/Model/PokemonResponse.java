package com.mx.PokeApi.Model;

import java.util.List;
import java.util.Map;

public class PokemonResponse {

    private int id;
    private String name;
    private List<String> habilidades;
    private List<String> types;
    private List<String> ataques;
    private Map<String, Integer> estadistias;
    private String sprite;

    
    public PokemonResponse() {
    }

    
    public PokemonResponse(int id, String name, List<String> habilidades, List<String> types, List<String> ataques,
                           Map<String, Integer> estadistias, String sprite) {
        this.id = id;
        this.name = name;
        this.habilidades = habilidades;
        this.types = types;
        this.ataques = ataques;
        this.estadistias = estadistias;
        this.sprite = sprite;
    }


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public List<String> getHabilidades() {
		return habilidades;
	}


	public void setHabilidades(List<String> habilidades) {
		this.habilidades = habilidades;
	}


	public List<String> getTypes() {
		return types;
	}


	public void setTypes(List<String> types) {
		this.types = types;
	}


	public List<String> getAtaques() {
		return ataques;
	}


	public void setAtaques(List<String> ataques) {
		this.ataques = ataques;
	}


	public Map<String, Integer> getEstadistias() {
		return estadistias;
	}


	public void setEstadistias(Map<String, Integer> estadistias) {
		this.estadistias = estadistias;
	}


	public String getSprite() {
		return sprite;
	}


	public void setSprite(String sprite) {
		this.sprite = sprite;
	}

    
    
}
