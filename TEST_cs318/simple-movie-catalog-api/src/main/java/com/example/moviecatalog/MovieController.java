package com.example.moviecatalog;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class MovieController {

    private final List<Movie> movies = new ArrayList<>();

    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return movies;
    }

    @PostMapping("/movies/add")
    public List<Movie> addMovie(@RequestParam String title, @RequestParam String director,
            @RequestParam int releaseYear) {
        Movie movie = new Movie(title, director, releaseYear);
        movies.add(movie);
        return movies;
    }

    @GetMapping("/movies/search")
    public Object searchMovie(@RequestParam String title) {
        List<Movie> foundMovies = movies.stream()
                .filter(m -> m.getTitle().equalsIgnoreCase(title))
                .collect(Collectors.toList());

        if (foundMovies.isEmpty()) {
            return "Movie not found";
        } else {
            return foundMovies.get(0);
        }
    }
}
