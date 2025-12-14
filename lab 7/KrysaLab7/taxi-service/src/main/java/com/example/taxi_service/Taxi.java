package com.example.taxi_service;

public class Taxi {
    private int id;
    private String carModel;
    private String plateNumber;
    private boolean isAvailable;

    public Taxi(int id, String carModel, String plateNumber, boolean isAvailable) {
        this.id = id;
        this.carModel = carModel;
        this.plateNumber = plateNumber;
        this.isAvailable = isAvailable;
    }

    public int getId() { return id; }
    public String getCarModel() { return carModel; }
    public String getPlateNumber() { return plateNumber; }
    public boolean isAvailable() { return isAvailable; }
}