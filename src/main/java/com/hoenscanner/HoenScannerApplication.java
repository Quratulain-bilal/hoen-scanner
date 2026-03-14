package com.hoenscanner;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hoenscanner.api.SearchResult;
import com.hoenscanner.resources.SearchResource;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class HoenScannerApplication extends Application<HoenScannerConfiguration> {

    public static void main(String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public String getName() {
        return "Hoen Scanner";
    }

    @Override
    public void initialize(Bootstrap<HoenScannerConfiguration> bootstrap) {
    }

    @Override
    public void run(HoenScannerConfiguration configuration, Environment environment) throws Exception {
        System.out.println("====================================");
        System.out.println("   Welcome to Hoen Scanner!");
        System.out.println("====================================");

        ObjectMapper mapper = environment.getObjectMapper();

        // Load rental cars and hotels from JSON files
        List<SearchResult> searchResults = new ArrayList<>();

        try (InputStream carsStream = getClass().getClassLoader().getResourceAsStream("rental_cars.json")) {
            if (carsStream != null) {
                List<SearchResult> cars = mapper.readValue(carsStream, new TypeReference<List<SearchResult>>() {});
                searchResults.addAll(cars);
            }
        }

        try (InputStream hotelsStream = getClass().getClassLoader().getResourceAsStream("hotels.json")) {
            if (hotelsStream != null) {
                List<SearchResult> hotels = mapper.readValue(hotelsStream, new TypeReference<List<SearchResult>>() {});
                searchResults.addAll(hotels);
            }
        }

        System.out.println("Loaded " + searchResults.size() + " search results.");

        // Register the search resource
        environment.jersey().register(new SearchResource(searchResults));
    }
}
