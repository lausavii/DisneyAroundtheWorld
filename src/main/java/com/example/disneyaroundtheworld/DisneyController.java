
package com.example.disneyaroundtheworld;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DisneyController {

    private static final Logger logger =
            LoggerFactory.getLogger(DisneyController.class);

    private final List<DisneyPark> parks = new ArrayList<>();

    public DisneyController() {
        parks.add(new DisneyPark(
                "Disneyland",
                "Anaheim, California",
                "Disneyland Resort",
                2
        ));

        parks.add(new DisneyPark(
                "Magic Kingdom",
                "Orlando, Florida",
                "Walt Disney World Resort",
                4
        ));

        parks.add(new DisneyPark(
                "Tokyo Disneyland",
                "Tokyo, Japan",
                "Tokyo Disney Resort",
                2
        ));

        parks.add(new DisneyPark(
                "Disneyland Park",
                "Marne-la-Vallée, France",
                "Disneyland Paris",
                2
        ));

        parks.add(new DisneyPark(
                "Hong Kong Disneyland",
                "Hong Kong",
                "Hong Kong Disneyland Resort",
                1
        ));

        parks.add(new DisneyPark(
                "Shanghai Disneyland",
                "Shanghai, China",
                "Shanghai Disney Resort",
                1
        ));
    }

    @GetMapping("/")
    public String home(Model model) {
        logger.info(
                "Home page requested. Displaying {} Disney parks",
                parks.size()
        );

        model.addAttribute("parks", parks);
        return "index";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam String query,
            Model model
    ) {
        logger.info(
                "Disney park search requested: query='{}'",
                query
        );

        try {
            List<DisneyPark> results = searchParks(query);

            logger.debug(
                    "Search for '{}' returned {} results",
                    query,
                    results.size()
            );

            if (results.isEmpty()) {
                logger.warn(
                        "No Disney parks found for query='{}'",
                        query
                );
            }

            model.addAttribute("parks", results);
            model.addAttribute("query", query);

            return "index";

        } catch (RuntimeException e) {
            logger.error(
                    "Failed to search Disney parks for query='{}'",
                    query,
                    e
            );
            throw e;
        }
    }

    public List<DisneyPark> searchParks(String query) {
        List<DisneyPark> results = new ArrayList<>();

        // Convert the search query to lowercase once
        String searchQuery = query.toLowerCase();

        for (DisneyPark park : parks) {
            if (park.getName().toLowerCase().contains(searchQuery)
                    || park.getLocation().toLowerCase().contains(searchQuery)) {
                results.add(park);
            }
        }

        return results;
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleMissingQuery(
            MissingServletRequestParameterException e) {

        logger.error(
                "Invalid search request: required parameter '{}' is missing",
                e.getParameterName()
        );

        return "error";
    }
}
