package com.example.taxiservice;

public class Car {
    private Long id;
    private String model;
    private String licensePlate;
    private Long driverId;

    public Car() {}

    public Car(Long id, String model, String licensePlate, Long driverId) {
        this.id = id;
        this.model = model;
        this.licensePlate = licensePlate;
        this.driverId = driverId;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }
}