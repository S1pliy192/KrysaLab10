package com.example.taxi_service;

public class Car {
    private String model;
    private String licensePlate;
    private String description;
    private String imageUrl;
    private String driverName;

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public Car(String model, String licensePlate, String description, String imageUrl, String driverName) {
        this.model = model;
        this.licensePlate = licensePlate;
        this.description = description;
        this.imageUrl = imageUrl;
        this.driverName = driverName;
    }


    public String getDriverName() {
        return driverName;
    }
}