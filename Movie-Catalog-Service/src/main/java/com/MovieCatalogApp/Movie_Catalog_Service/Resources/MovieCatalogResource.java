package com.MovieCatalogApp.Movie_Catalog_Service.Resources;

import com.MovieCatalogApp.Movie_Catalog_Service.Models.CatalogItem;
import com.MovieCatalogApp.Movie_Catalog_Service.Models.Movie;
import com.MovieCatalogApp.Movie_Catalog_Service.Models.Rating;
import com.MovieCatalogApp.Movie_Catalog_Service.Models.UserRatings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.lang.reflect.ParameterizedType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/catalog")
public class MovieCatalogResource {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    //this is for the other way to call rest instead of the deprecated restTemplate
    private WebClient.Builder webClientBuilder;

    @RequestMapping(method = RequestMethod.GET , value = "/{userId}")
    public List<CatalogItem> getCatalog(@PathVariable("userId") String userId)
    {
        UserRatings rating = restTemplate.getForObject("http://RATING-DATA-SERVICE/rating/users/jdfh", UserRatings.class);

        //if we used List instead of the object
//        ResponseEntity<List<Rating>> response = restTemplate.exchange(
//                "http://localhos...", // URL
//                HttpMethod.GET,                  // نوع الطلب
//                null,                            // مفيش request body
//                new ParameterizedTypeReference<List<Rating>>() {}
//        );
//
//        List<Rating> ratings = response.getBody();


        return rating.getUserRating().stream().map(rate ->
                {
                    //sync
                    //we should make sure that the class has empty constructor
                    Movie m = restTemplate.getForObject("http://MOVIE-INFO-SERVICE/movies/"+ rate.getMovieId(), Movie.class);

                   /* Movie m = webClientBuilder.build()
                            .get()  //the method can be post, put ...
                            .uri("http://localhost:8082/movies/"+ rate.getMovieId())
                            .retrieve()
                            .bodyToMono(Movie.class)  //this is a promise to come in the future (async)
                            .block();     //async for the function
                    */

                    return new CatalogItem(m.getName(), m.getDesc(), rate.getRating());
                }
        ).collect(Collectors.toList());
    }
}
