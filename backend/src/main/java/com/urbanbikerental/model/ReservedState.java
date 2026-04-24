package com.urbanbikerental.model;

public class ReservedState implements BikeState {

    @Override
    public String name() {
        return "RESERVADA";
    }

    @Override
    public void startRide(ElectricBike bike) {
        bike.setState(new InUseState());
    }

    @Override
    public void sendToMaintenance(ElectricBike bike) {
        bike.setState(new MaintenanceState());
    }
}
