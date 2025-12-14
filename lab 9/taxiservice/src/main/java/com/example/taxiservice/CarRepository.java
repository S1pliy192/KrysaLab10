package com.example.taxiservice;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import com.example.taxiservice.Car;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class CarRepository {

    private final JdbcTemplate jdbcTemplate;

    public CarRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Car> carRowMapper = (rs, rowNum) -> {
        Car car = new Car();
        car.setId(rs.getLong("id"));
        car.setModel(rs.getString("model"));
        car.setLicensePlate(rs.getString("license_plate"));
        car.setDriverId(rs.getLong("driver_id"));
        return car;
    };

    public List<Car> findAll() {
        return jdbcTemplate.query("SELECT * FROM cars", carRowMapper);
    }

    public void save(Car car) {
        String sql = "INSERT INTO cars (model, license_plate, driver_id) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, car.getModel());
            ps.setString(2, car.getLicensePlate());

            // Перевірка на null для driverId
            if (car.getDriverId() != null) {
                ps.setLong(3, car.getDriverId());
            } else {
                ps.setNull(3, java.sql.Types.INTEGER);
            }
            return ps;
        }, keyHolder);

        System.out.println("Створено авто з ID: " + keyHolder.getKey());
    }
}