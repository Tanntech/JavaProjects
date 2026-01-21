package com.demo.beans;

public class ShortMovie extends Movie {
    private String topic;

    public ShortMovie(int movieId, String mname, int duration, String actor, String actress, String releaseDate, String topic) {
        super(movieId, mname, duration, actor, actress, releaseDate);
        this.topic = topic;
    }

    @Override
    public String getType() {
        return "ShortMovie";
    }

    @Override
    public String toString() {
        return super.toString()+" Topic:"+topic;
    }
}
