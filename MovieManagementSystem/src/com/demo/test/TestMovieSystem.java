package com.demo.test;

import java.util.Scanner;
import com.demo.service.MovieService;
import com.demo.service.MovieServiceImpl;

public class TestMovieSystem {
    public static void main(String[] args) {
        MovieService mservice = new MovieServiceImpl();
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("1.Add 2.Delete 3.DisplayByType 4.Exit");
            ch = sc.nextInt();

            switch(ch) {
                case 1: mservice.addNewMovie(); break;
                case 2: mservice.deleteMovie(); break;
                case 3: mservice.displayMoviesByType(); break;
            }
        } while(ch != 4);
        sc.close();
    }
}
