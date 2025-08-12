package com.moviecatalogue.service;

import com.moviecatalogue.model.FavoriteMovie;
import com.moviecatalogue.repository.FavoriteMovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteMovieService {

    private final FavoriteMovieRepository repository;

    public void addFavorite(FavoriteMovie movie) {
        repository.save(movie);
    }

    public void removeFavorite(int id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            System.out.println("Movie with ID " + id + " not found in favorites.");
        }
    }

    public boolean isFavorite(int id) {
        return repository.existsById(id);
    }

    public List<FavoriteMovie> getAllFavorites() {
        return repository.findAll();
    }
}
