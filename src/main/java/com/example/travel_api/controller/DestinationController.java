package com.example.travel_api.controller;

import com.example.travel_api.aspect.LogExecutionTime;
import com.example.travel_api.entity.Destination;
import com.example.travel_api.service.DestinationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/destinations")
@RequiredArgsConstructor
public class DestinationController {

    private final DestinationService destinationService;

    @GetMapping
    public Map<String, Object> getAllDestinations() {
        long startTime = System.currentTimeMillis();

        List<Destination> destinations = destinationService.getAllDestination();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        Map<String, Object> response = new HashMap<>();
        response.put("destination", destinations);
        response.put("responseTime", duration + "ms");
        response.put("cached", duration < 1000);

        return response;
    }

    @GetMapping("/{id}")
    @LogExecutionTime
    public Destination getDestination(@PathVariable Long id) {
        Destination destination = destinationService.getDestination(id);
        return destination;
    }

    @PostMapping
    public Destination createDestination(@RequestBody Destination destination) {
        return destinationService.createDestination(destination);
    }

    @PutMapping("/{id}")
    public Destination updateDestination(
            @PathVariable Long id,
            @RequestBody Destination destination
    ) {
        return destinationService.updateDestination(id, destination);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/country/{country}")
    public List<Destination> getDestinationsByCountry(@PathVariable String country) {
        return destinationService.getDestinationsByCountry(country);
    }

    @GetMapping("/search")
    public List<Destination> searchDestinations(@RequestParam String keyword) {
        return destinationService.searchDestinations(keyword);
    }

    @GetMapping("/top-rated")
    public List<Destination> getTopRatedDestinations() {
        return destinationService.getTopRatedDestinations();
    }
}
