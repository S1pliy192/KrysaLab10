package com.example.taxi_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/taxi")
public class TaxiController {

    @GetMapping
    public List<Taxi> getAllTaxis() {
        // Створюємо список машин (імітація бази даних)
        List<Taxi> fleet = new ArrayList<>();
        fleet.add(new Taxi(1, "Toyota Prius", "AA5555KA", true));
        fleet.add(new Taxi(2, "Renault Logan", "BC1234AI", false));
        fleet.add(new Taxi(3, "Skoda Octavia", "KA9876BM", true));

        return fleet; // Spring сам перетворить це в JSON
    }
}
