package com.demo.dao;

import java.util.Set;
import com.demo.beans.Movie;

public interface MovieDao {
    boolean addMovie(Movie m);
    boolean deleteMovie(int movieId);
    Set<Movie> getAllMovies();
}
