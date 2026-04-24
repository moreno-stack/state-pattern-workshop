package com.urbanbikerental.dto;

import com.urbanbikerental.model.ElectricBike;

public record BikeResponse(
        Long id,
        String code,
        String model,
        String station,
        int batteryLevel,
        String state
) {
    public static BikeResponse from(ElectricBike bike) {
        return new BikeResponse(
                bike.getId(),
                bike.getCode(),
                bike.getModel(),
                bike.getStation(),
                bike.getBatteryLevel(),
                bike.getStateName()
        );
    }
}
