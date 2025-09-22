package com.example.car_catalog.controller;

import com.example.car_catalog.model.Car;
import com.example.car_catalog.service.CarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("cars", carService.findAll());
        return "index";
    }

    @PostMapping("/cars")
    public String addCar(@RequestParam String brand,
                         @RequestParam String model,
                         @RequestParam int year) {
        Car car = new Car(brand, model, year);
        carService.add(car);
        return "redirect:/";
    }
}
