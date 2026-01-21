package com.demo.dao;

import java.util.HashSet;
import java.util.Set;
import com.demo.beans.Movie;

public class MovieDaoImpl implements MovieDao {
    private static Set<Movie> movieSet = new HashSet<>();

    @Override
    public boolean addMovie(Movie m) {
        return movieSet.add(m); // false if duplicate movieId
    }

    @Override
    public boolean deleteMovie(int movieId) {
        return movieSet.removeIf(m -> m.getMovieId() == movieId);
    }

    @Override
    public Set<Movie> getAllMovies() {
        return movieSet;
    }
}
