package com.moviecatalogue.controller;

import com.moviecatalogue.model.FavoriteMovie;
import com.moviecatalogue.model.Movie;
import com.moviecatalogue.service.FavoriteMovieService;
import com.moviecatalogue.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;
    private final FavoriteMovieService favoriteMovieService;

    @GetMapping("/")
    public String home(@RequestParam(value = "query", required = false) String query, Model model) {
        if (query != null && !query.isEmpty()) {
            model.addAttribute("movies", movieService.searchMovies(query));
            model.addAttribute("searchQuery", query);
        } else {
            model.addAttribute("movies", movieService.getTrendingMovies());
        }
        return "index";
    }

    @GetMapping("/movie/{id}")
    public String movieDetails(@PathVariable int id, Model model) {
        Movie movie = movieService.getMovieById(id);
        boolean isFavorite = favoriteMovieService.isFavorite(id);
        model.addAttribute("movie", movie);
        model.addAttribute("isFavorite", isFavorite);
        return "details";
    }

    @GetMapping("/favorites")
    public String showFavorites(Model model) {
        model.addAttribute("favorites", favoriteMovieService.getAllFavorites());
        return "favorites"; // this corresponds to favorites.html
    }


    @PostMapping("/favorites/remove")
    public String removeFavorite(@RequestParam int id) {
        favoriteMovieService.removeFavorite(id);
        return "redirect:/favorites";
    }


}
