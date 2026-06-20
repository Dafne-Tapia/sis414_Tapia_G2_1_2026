package com.example.Dafne.service;

import com.example.Dafne.model.Pelicula;
import com.example.Dafne.repository.PeliculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaService {

    private final PeliculaRepository peliculaRepository;

    public PeliculaService(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    public List<Pelicula> obtenerTodas() {
        return peliculaRepository.findAll();
    }

    public Pelicula guardarNuevaPelicula(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    public Pelicula actualizarPelicula(Long id, Pelicula pelicula) {
        if (!peliculaRepository.existsById(id)) {
            throw new RuntimeException("Película no encontrada con id: " + id);
        }
        pelicula.setId(id);
        return peliculaRepository.save(pelicula);
    }

    public boolean eliminarPelicula(Long id) {
        if (!peliculaRepository.existsById(id)) {
            return false;
        }
        peliculaRepository.deleteById(id);
        return true;
    }
}
