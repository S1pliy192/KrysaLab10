package com.example.taxiservice;

import org.springframework.stereotype.Service;
import com.example.taxiservice.Car;
import com.example.taxiservice.CarRepository;
import java.util.List;

@Service
public class CarService {
    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public void addCar(Car car) {
        carRepository.save(car);
    }
}