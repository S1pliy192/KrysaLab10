package com.example.taxiservice;

import org.springframework.web.bind.annotation.*;
import com.example.taxiservice.Car;
import com.example.taxiservice.CarService;
import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public List<Car> getAll() {
        return carService.getAllCars();
    }

    @PostMapping
    public void add(@RequestBody Car car) {
        carService.addCar(car);
    }
}