package com.MovieCatalogApp.Rating_Data_Service.Controllers;

import com.MovieCatalogApp.Rating_Data_Service.Models.Rating;
import com.MovieCatalogApp.Rating_Data_Service.Models.UserRatings;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping(value = "/rating")
public class RatingController {

    @RequestMapping(method = RequestMethod.GET, value = "/{movieId}")
    public Rating getMovieRating(@PathVariable("movieId") String movieId)
    {
        return new Rating(movieId, 3);
    }

    //we are tring another approach to return an object instead of list
    //because it will help us in the future if we need to add a new attribute
    //all who waiting for a list will break there code but if the object has an additional attribute iot will not be broken
    @RequestMapping(method = RequestMethod.GET, value = "users/{userId}")
    public UserRatings getUserRatings(@PathVariable("userId") String userId)
    {
        List<Rating> rating = Arrays.asList(
                new Rating("1", 3),
                new Rating("2",5)
        );
        return new UserRatings(rating);
    }
}
