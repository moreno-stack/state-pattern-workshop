package com.urbanbikerental.model;

public interface BikeState {

    // Cada estado expone su nombre para que el frontend y la API lo puedan mostrar.
    String name();

    default void reserve(ElectricBike bike) {
        throw new IllegalStateException("La bicicleta no se puede reservar en estado " + name());
    }

    default void startRide(ElectricBike bike) {
        throw new IllegalStateException("La bicicleta no puede iniciar recorrido en estado " + name());
    }

    default void endRide(ElectricBike bike) {
        throw new IllegalStateException("La bicicleta no puede finalizar recorrido en estado " + name());
    }

    default void sendToMaintenance(ElectricBike bike) {
        throw new IllegalStateException("La bicicleta no puede entrar a mantenimiento en estado " + name());
    }

    default void finishMaintenance(ElectricBike bike) {
        throw new IllegalStateException("La bicicleta no puede salir de mantenimiento en estado " + name());
    }
}
