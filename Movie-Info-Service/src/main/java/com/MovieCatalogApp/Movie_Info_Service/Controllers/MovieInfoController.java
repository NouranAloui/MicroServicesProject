package com.MovieCatalogApp.Movie_Info_Service.Controllers;

import com.MovieCatalogApp.Movie_Info_Service.Models.Movie;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/movies")
public class MovieInfoController {

    @RequestMapping(method = RequestMethod.GET, value = "/{movieId}")
    public Movie getMovieInfo(@PathVariable("movieId") String movieId)
    {
        return new Movie("Movie1Info", "Movie1DescInfo", movieId);
    }
}
