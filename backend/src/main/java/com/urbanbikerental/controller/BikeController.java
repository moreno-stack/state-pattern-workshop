package com.urbanbikerental.controller;

import com.urbanbikerental.dto.BikeResponse;
import com.urbanbikerental.service.BikeRentalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bikes")
public class BikeController {

    private final BikeRentalService rentalService;

    public BikeController(BikeRentalService rentalService) {
        this.rentalService = rentalService;
    }

    @GetMapping
    public List<BikeResponse> listBikes() {
        return rentalService.findAll();
    }

    @PostMapping("/{id}/reserve")
    public ResponseEntity<?> reserve(@PathVariable Long id) {
        return execute(() -> rentalService.reserve(id));
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<?> start(@PathVariable Long id) {
        return execute(() -> rentalService.startRide(id));
    }

    @PostMapping("/{id}/finish")
    public ResponseEntity<?> finish(@PathVariable Long id, @RequestBody(required = false) Map<String, String> body) {
        // La estacion se recibe opcionalmente para simular donde termina el recorrido.
        String station = body == null ? null : body.get("station");
        return execute(() -> rentalService.finishRide(id, station));
    }

    @PostMapping("/{id}/maintenance")
    public ResponseEntity<?> maintenance(@PathVariable Long id) {
        return execute(() -> rentalService.sendToMaintenance(id));
    }

    @PostMapping("/{id}/available")
    public ResponseEntity<?> available(@PathVariable Long id, @RequestBody(required = false) Map<String, String> body) {
        String station = body == null ? null : body.get("station");
        return execute(() -> rentalService.finishMaintenance(id, station));
    }

    private ResponseEntity<?> execute(Action action) {
        try {
            return ResponseEntity.ok(action.run());
        } catch (IllegalArgumentException | IllegalStateException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    @FunctionalInterface
    private interface Action {
        BikeResponse run();
    }
}
