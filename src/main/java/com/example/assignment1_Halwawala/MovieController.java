package com.example.assignment1_Halwawala;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class MovieController {

    private List<Movie> movies = new ArrayList<>();

    // constructor to load the movies manually that will have the access to postman
    public MovieController() {
        movies.add(new Movie("Bahubali: The Beginning", 2015, "Epic tale of betrayal and heroism in a kingdom", 8.0));
        movies.add(new Movie("Bahubali: The Conclusion", 2017, "The thrilling conclusion of the epic saga", 8.2));
        movies.add(new Movie("Chhichhore", 2019, "A story about friendship, failure, and life lessons", 8.1));
        movies.add(new Movie("3 Idiots", 2009, "A heartwarming story about friendship and following your passion", 9.0));
        movies.add(new Movie("Dangal", 2016, "A father trains his daughters to become world-class wrestlers", 9.2));
        movies.add(new Movie("Zindagi Na Milegi Dobara", 2011, "Three friends embark on a life-changing road trip in Spain", 8.5));
        movies.add(new Movie("Lagaan", 2001, "Villagers challenge British officers to a cricket match to avoid taxes", 8.8));
        movies.add(new Movie("Barfi!", 2012, "A touching tale of love and friendship involving a mute and deaf man", 8.6));
        movies.add(new Movie("Bajrangi Bhaijaan", 2015, "A man helps a mute girl reunite with her family across borders", 8.4));
        movies.add(new Movie("Andhadhun", 2018, "A blind pianist becomes embroiled in a darkly comedic murder mystery", 8.3));
        movies.add(new Movie("Padmaavat", 2018, "Historical drama depicting Queen Padmavati and the siege of Chittor", 7.9));
        movies.add(new Movie("Kabir Singh", 2019, "A surgeon spirals into self-destruction after a lost love", 7.2));
        movies.add(new Movie("Tanhaji: The Unsung Warrior", 2020, "Maratha warrior Tanhaji fights the Mughals", 7.8));
        movies.add(new Movie("Chhichhore", 2019, "A group of friends reunite to help a student overcome failure", 8.1));
        movies.add(new Movie("Queen", 2013, "A young woman embarks on a solo honeymoon journey of self-discovery", 8.2));
        movies.add(new Movie("Raazi", 2018, "A young woman becomes a spy to serve her country during the 1971 war", 8.0));
        movies.add(new Movie("PK", 2014, "An alien questions human beliefs and society's norms", 8.1));
        movies.add(new Movie("Swades", 2004, "An NRI returns to India to bring change to his village", 8.2));
        movies.add(new Movie("The Shawshank Redemption", 1994, "Two imprisoned men bond over years, finding hope and redemption", 9.3));
        movies.add(new Movie("Forrest Gump", 1994, "The extraordinary life journey of a simple man through historical events", 8.8));
    }

    // GET Method to Read all movies
    @GetMapping("/movies")
    public List<Movie> findAll()
    {
        return movies;
    }

    // POST Method to Insert a new movie
    @PostMapping("/movies")
    public String createMovie(@RequestBody Movie movie) {
        movies.add(movie);
        return "Movie created";
    }

    // PUT Method to Update a movie by index
    @PutMapping("/movies/{index}")
    public String updateMovie(@PathVariable int index, @RequestBody Movie movie) {
        //To update the movie, we need to check the index condition
        if (index < 0 || index >= movies.size()) {
            movies.set(index, movie);
            return "Invalid index, movie not found";
        }
        else
        {
            movies.set(index, movie);
            return "Movie updated";
        }
    }

    // DELETE Method to Remove a movie by index
    @DeleteMapping("/movies/{index}")
    public String deleteMovie(@PathVariable int index) {
        //To delete the movie, we need to check the index condition
        if (index < 0 || index >= movies.size()) {
            return "Invalid index, movie not found";
        }
        else
        {
            movies.remove(index);
            return "Movie deleted";
        }
    }
}