package com.moviecatalogue.service;

import com.moviecatalogue.model.Movie;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
@RequiredArgsConstructor
public class MovieService {

    @Value("${tmdb.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<Movie> getTrendingMovies() {
        String url = "https://api.themoviedb.org/3/trending/movie/week?api_key=" + apiKey;
        Map<String, Object> response = restTemplate.getForObject(url, Map.class);
        List<Map<String, Object>> results = (List<Map<String, Object>>) response.get("results");

        List<Movie> movies = new ArrayList<>();
        for (Map<String, Object> result : results) {
            Movie movie = new Movie();
            movie.setId((Integer) result.get("id"));
            movie.setTitle((String) result.get("title"));
            movie.setPosterPath((String) result.get("poster_path"));
            movie.setOverview((String) result.get("overview"));
            movie.setReleaseDate((String) result.get("release_date"));
            movie.setRating(((Number) result.get("vote_average")).doubleValue());
            movies.add(movie);
        }

        return movies;
    }

    public Movie getMovieById(int id) {
        String url = "https://api.themoviedb.org/3/movie/" + id + "?api_key=" + apiKey;
        return restTemplate.getForObject(url, Movie.class);
    }

    public List<Movie> searchMovies(String query) {
        String url = "https://api.themoviedb.org/3/search/movie?api_key=" + apiKey + "&query=" + query;
        Map<String, Object> response = restTemplate.getForObject(url, Map.class);
        List<Map<String, Object>> results = (List<Map<String, Object>>) response.get("results");

        List<Movie> movies = new ArrayList<>();
        for (Map<String, Object> result : results) {
            Movie movie = new Movie();
            movie.setId((Integer) result.get("id"));
            movie.setTitle((String) result.get("title"));
            movie.setPosterPath((String) result.get("poster_path"));
            movie.setOverview((String) result.get("overview"));
            movie.setReleaseDate((String) result.get("release_date"));
            movie.setRating(((Number) result.get("vote_average")).doubleValue());
            movies.add(movie);
        }

        return movies;
    }
}
