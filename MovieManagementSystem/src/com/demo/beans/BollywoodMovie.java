package com.demo.beans;

public class BollywoodMovie extends Movie {
    private int songCount;
    private String singer;

    public BollywoodMovie(int movieId, String mname, int duration, String actor, String actress, String releaseDate, int songCount, String singer) {
        super(movieId, mname, duration, actor, actress, releaseDate);
        this.songCount = songCount;
        this.singer = singer;
    }

    @Override
    public String getType() {
        return "BollywoodMovie";
    }

    @Override
    public String toString() {
        return super.toString()+" Songs:"+songCount+" Singer:"+singer;
    }
}
