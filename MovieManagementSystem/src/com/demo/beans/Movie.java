package com.demo.beans;

public abstract class Movie {
    private int movieId;
    private String mname;
    private int duration;
    private String actor;
    private String actress;
    private String releaseDate;

    public Movie(int movieId, String mname, int duration, String actor, String actress, String releaseDate) {
        this.movieId = movieId;
        this.mname = mname;
        this.duration = duration;
        this.actor = actor;
        this.actress = actress;
        this.releaseDate = releaseDate;
    }

    public int getMovieId() {
        return movieId;
    }

    @Override
    public int hashCode() {
        return movieId;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Movie) {
            return this.movieId == ((Movie)obj).movieId;
        }
        return false;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return movieId+" "+mname+" "+duration+" "+actor+" "+actress+" "+releaseDate;
    }
}
