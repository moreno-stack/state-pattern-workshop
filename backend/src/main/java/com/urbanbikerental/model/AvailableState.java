package com.urbanbikerental.model;

public class AvailableState implements BikeState {

    @Override
    public String name() {
        return "DISPONIBLE";
    }

    @Override
    public void reserve(ElectricBike bike) {
        bike.setState(new ReservedState());
    }

    @Override
    public void sendToMaintenance(ElectricBike bike) {
        bike.setState(new MaintenanceState());
    }
}
