package com.MovieCatalogApp.Movie_Catalog_Service.Models;

public class Movie {
    private String name;
    private String desc;
    private String movieId;

    public Movie(String name, String desc, String movieId) {
        this.name = name;
        this.desc = desc;
        this.movieId = movieId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getMovieId() {
        return movieId;
    }

    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }
}
