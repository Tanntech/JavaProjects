package com.demo.service;

import java.util.Scanner;
import com.demo.beans.*;
import com.demo.dao.MovieDao;
import com.demo.dao.MovieDaoImpl;

public class MovieServiceImpl implements MovieService {
    private MovieDao mdao = new MovieDaoImpl();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void addNewMovie() {
        System.out.println("1.ShortMovie 2.BollywoodMovie:");
        int ch = sc.nextInt();
        System.out.println("Enter MovieId, Name, Duration, Actor, Actress, ReleaseDate:");
        int id = sc.nextInt(); String name=sc.next(); int dur=sc.nextInt(); String actor=sc.next(); String actress=sc.next(); String rel=sc.next();

        if (ch==1) {
            System.out.println("Enter Topic:");
            String topic=sc.next();
            mdao.addMovie(new ShortMovie(id,name,dur,actor,actress,rel,topic));
        } else {
            System.out.println("Enter SongCount and Singer:");
            int scount=sc.nextInt(); String singer=sc.next();
            mdao.addMovie(new BollywoodMovie(id,name,dur,actor,actress,rel,scount,singer));
        }
        System.out.println("Added Successfully!");
    }

    @Override
    public void deleteMovie() {
        System.out.println("Enter MovieId:");
        int id=sc.nextInt();
        if(mdao.deleteMovie(id)) System.out.println("Deleted!");
        else System.out.println("Movie Not Found!");
    }

    @Override
    public void displayMoviesByType() {
        System.out.println("Enter Type (ShortMovie/BollywoodMovie):");
        String type=sc.next();
        mdao.getAllMovies()
            .stream()
            .filter(m -> m.getType().equalsIgnoreCase(type))
            .forEach(System.out::println);
    }
}
