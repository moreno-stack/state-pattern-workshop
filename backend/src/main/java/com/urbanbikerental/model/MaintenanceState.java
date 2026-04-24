package com.urbanbikerental.model;

public class MaintenanceState implements BikeState {

    @Override
    public String name() {
        return "MANTENIMIENTO";
    }

    @Override
    public void finishMaintenance(ElectricBike bike) {
        bike.setBatteryLevel(100);
        bike.setState(new AvailableState());
    }
}
