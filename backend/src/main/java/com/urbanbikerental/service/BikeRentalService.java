package com.urbanbikerental.service;

import com.urbanbikerental.dto.BikeResponse;
import com.urbanbikerental.model.AvailableState;
import com.urbanbikerental.model.ElectricBike;
import com.urbanbikerental.model.InUseState;
import com.urbanbikerental.model.MaintenanceState;
import com.urbanbikerental.model.ReservedState;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BikeRentalService {

    // Para este caso de estudio usamos una flota en memoria para concentrarnos en el patron State.
    private final Map<Long, ElectricBike> bikeFleet = new LinkedHashMap<>();

    public BikeRentalService() {
        bikeFleet.put(1L, new ElectricBike(1L, "ECO-101", "Urban Lite", "Centro", 92, new AvailableState()));
        bikeFleet.put(2L, new ElectricBike(2L, "ECO-102", "Urban Pro", "Norte", 76, new ReservedState()));
        bikeFleet.put(3L, new ElectricBike(3L, "ECO-103", "City Max", "Sur", 61, new InUseState()));
        bikeFleet.put(4L, new ElectricBike(4L, "ECO-104", "City Max", "Taller", 100, new MaintenanceState()));
    }

    public List<BikeResponse> findAll() {
        return bikeFleet.values().stream()
                .sorted(Comparator.comparing(ElectricBike::getId))
                .map(BikeResponse::from)
                .toList();
    }

    public BikeResponse reserve(Long id) {
        ElectricBike selectedBike = findBikeById(id);
        selectedBike.reserve();
        return BikeResponse.from(selectedBike);
    }

    public BikeResponse startRide(Long id) {
        ElectricBike selectedBike = findBikeById(id);
        selectedBike.startRide();
        return BikeResponse.from(selectedBike);
    }

    public BikeResponse finishRide(Long id, String newStation) {
        ElectricBike selectedBike = findBikeById(id);
        selectedBike.endRide();
        if (newStation != null && !newStation.isBlank()) {
            selectedBike.setStation(newStation.trim());
        }
        return BikeResponse.from(selectedBike);
    }

    public BikeResponse sendToMaintenance(Long id) {
        ElectricBike selectedBike = findBikeById(id);
        selectedBike.sendToMaintenance();
        selectedBike.setStation("Taller");
        return BikeResponse.from(selectedBike);
    }

    public BikeResponse finishMaintenance(Long id, String station) {
        ElectricBike selectedBike = findBikeById(id);
        selectedBike.finishMaintenance();
        if (station != null && !station.isBlank()) {
            selectedBike.setStation(station.trim());
        }
        return BikeResponse.from(selectedBike);
    }

    private ElectricBike findBikeById(Long id) {
        ElectricBike selectedBike = bikeFleet.get(id);
        if (selectedBike == null) {
            throw new IllegalArgumentException("No existe una bicicleta con id " + id);
        }
        return selectedBike;
    }
}
