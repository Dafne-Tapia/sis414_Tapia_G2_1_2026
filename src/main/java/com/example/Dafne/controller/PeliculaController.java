package com.example.Dafne.controller;

import com.example.Dafne.model.Pelicula;
import com.example.Dafne.service.PeliculaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/peliculas")
@CrossOrigin(origins = "*")
public class PeliculaController {

    private final PeliculaService peliculaService;

    public PeliculaController(PeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    @GetMapping
    public ResponseEntity<List<Pelicula>> obtenerTodas() {
        List<Pelicula> peliculas = peliculaService.obtenerTodas();
        if (peliculas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(peliculas);
    }

    @PostMapping
    public ResponseEntity<Pelicula> agregar(@RequestBody Pelicula pelicula) {
        Pelicula nueva = peliculaService.guardarNuevaPelicula(pelicula);
        return ResponseEntity.status(201).body(nueva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pelicula> actualizar(@PathVariable Long id, @RequestBody Pelicula pelicula) {
        try {
            Pelicula actualizada = peliculaService.actualizarPelicula(id, pelicula);
            return ResponseEntity.ok(actualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        boolean eliminado = peliculaService.eliminarPelicula(id);
        if (eliminado) {
            return ResponseEntity.ok("Película eliminada exitosamente");
        }
        return ResponseEntity.notFound().build();
    }
}
