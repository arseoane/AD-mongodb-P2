package org.example.admongodbp2.controller;

import jakarta.validation.Valid;
import org.example.admongodbp2.dto.EntrenadorRequest;
import org.example.admongodbp2.exception.ResourceConflictException;
import org.example.admongodbp2.exception.ResourceNotFoundException;
import org.example.admongodbp2.model.Entrenador;
import org.example.admongodbp2.repository.EntrenadorRepository;
import org.example.admongodbp2.repository.PokemonRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/entrenadores")
public class EntrenadorController {

    private final EntrenadorRepository entrenadorRepository;
    private final PokemonRepository pokemonRepository;

    public EntrenadorController(EntrenadorRepository entrenadorRepository, PokemonRepository pokemonRepository) {
        this.entrenadorRepository = entrenadorRepository;
        this.pokemonRepository = pokemonRepository;
    }

    @PostMapping
    public ResponseEntity<Entrenador> create(@Valid @RequestBody EntrenadorRequest request) {
        Entrenador entrenador = entrenadorRepository.save(
                new Entrenador(request.nombre(), request.edad(), request.ciudad()));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(entrenador.getId())
                .toUri();
        return ResponseEntity.created(location).body(entrenador);
    }

    @GetMapping
    public List<Entrenador> findAll() {
        return entrenadorRepository.findAll();
    }

    @GetMapping("/{id}")
    public Entrenador findById(@PathVariable String id) {
        return requireEntrenador(id);
    }

    @PutMapping("/{id}")
    public Entrenador update(@PathVariable String id, @Valid @RequestBody EntrenadorRequest request) {
        Entrenador entrenador = requireEntrenador(id);
        entrenador.setNombre(request.nombre());
        entrenador.setEdad(request.edad());
        entrenador.setCiudad(request.ciudad());
        return entrenadorRepository.save(entrenador);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        Entrenador entrenador = requireEntrenador(id);
        if (pokemonRepository.existsByTrainerId(id)) {
            throw new ResourceConflictException(
                    "No se puede eliminar el entrenador porque tiene Pokémon asociados");
        }
        entrenadorRepository.delete(entrenador);
        return ResponseEntity.noContent().build();
    }

    private Entrenador requireEntrenador(String id) {
        return entrenadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el entrenador con id " + id));
    }
}
