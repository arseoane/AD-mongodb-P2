package org.example.admongodbp2.controller;

import jakarta.validation.Valid;
import org.example.admongodbp2.dto.PokemonRequest;
import org.example.admongodbp2.exception.ResourceNotFoundException;
import org.example.admongodbp2.model.Entrenador;
import org.example.admongodbp2.model.Pokemon;
import org.example.admongodbp2.repository.EntrenadorRepository;
import org.example.admongodbp2.repository.PokemonRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    public PokemonController(PokemonRepository pokemonRepository, EntrenadorRepository entrenadorRepository) {
        this.pokemonRepository = pokemonRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    @PostMapping
    public ResponseEntity<Pokemon> create(@Valid @RequestBody PokemonRequest request) {
        requireEntrenador(request.trainerId());
        Pokemon pokemon = pokemonRepository.save(new Pokemon(
                request.nombre(), request.tipo(), request.nivel(), request.habilidades(), request.trainerId()));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(pokemon.getId())
                .toUri();
        return ResponseEntity.created(location).body(pokemon);
    }

    @GetMapping
    public List<Pokemon> findAll() {
        return pokemonRepository.findAll();
    }

    @GetMapping("/{id}")
    public Pokemon findById(@PathVariable String id) {
        return requirePokemon(id);
    }

    @GetMapping("/{id}/entrenador")
    public Entrenador findEntrenador(@PathVariable String id) {
        Pokemon pokemon = requirePokemon(id);
        return requireEntrenador(pokemon.getTrainerId());
    }

    @PutMapping("/{id}")
    public Pokemon update(@PathVariable String id, @Valid @RequestBody PokemonRequest request) {
        Pokemon pokemon = requirePokemon(id);
        requireEntrenador(request.trainerId());
        pokemon.setNombre(request.nombre());
        pokemon.setTipo(request.tipo());
        pokemon.setNivel(request.nivel());
        pokemon.setHabilidades(request.habilidades());
        pokemon.setTrainerId(request.trainerId());
        return pokemonRepository.save(pokemon);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        Pokemon pokemon = requirePokemon(id);
        pokemonRepository.delete(pokemon);
        return ResponseEntity.noContent().build();
    }

    private Pokemon requirePokemon(String id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el Pokémon con id " + id));
    }

    private Entrenador requireEntrenador(String id) {
        return entrenadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el entrenador con id " + id));
    }
}
