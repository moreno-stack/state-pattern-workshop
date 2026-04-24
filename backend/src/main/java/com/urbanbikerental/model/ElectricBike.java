package com.urbanbikerental.model;

public class ElectricBike {

    private final Long id;
    private final String code;
    private final String model;
    private String station;
    private int batteryLevel;
    private BikeState state;

    public ElectricBike(Long id, String code, String model, String station, int batteryLevel, BikeState state) {
        this.id = id;
        this.code = code;
        this.model = model;
        this.station = station;
        this.batteryLevel = batteryLevel;
        this.state = state;
    }

    // La bicicleta delega el comportamiento al estado actual en lugar de usar if o switch.
    public void reserve() {
        state.reserve(this);
    }

    public void startRide() {
        state.startRide(this);
    }

    public void endRide() {
        state.endRide(this);
    }

    public void sendToMaintenance() {
        state.sendToMaintenance(this);
    }

    public void finishMaintenance() {
        state.finishMaintenance(this);
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getModel() {
        return model;
    }

    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public BikeState getState() {
        return state;
    }

    public void setState(BikeState state) {
        this.state = state;
    }

    public String getStateName() {
        return state.name();
    }
}
