package com.example.car_catalog.service;

import com.example.car_catalog.model.Car;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {
    private final List<Car> cars = new ArrayList<>();

    @PostConstruct
    public void init() {
        cars.add(new Car("Fiat", "Fusca", 1986));
        cars.add(new Car("Fiat", "Uno", 2007));
        cars.add(new Car("Ford", "Corola", 2004));
    }

    public List<Car> findAll() {
        return new ArrayList<>(cars);
    }

    public void add(Car car) {
        cars.add(car);
    }
}
