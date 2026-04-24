package com.urbanbikerental.model;

public class InUseState implements BikeState {

    @Override
    public String name() {
        return "EN_USO";
    }

    @Override
    public void endRide(ElectricBike bike) {
        bike.setBatteryLevel(Math.max(10, bike.getBatteryLevel() - 15));
        bike.setState(new AvailableState());
    }

    @Override
    public void sendToMaintenance(ElectricBike bike) {
        bike.setState(new MaintenanceState());
    }
}
