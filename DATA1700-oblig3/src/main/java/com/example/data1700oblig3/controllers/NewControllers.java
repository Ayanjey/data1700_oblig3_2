package com.example.data1700oblig3.controllers;

import com.example.data1700oblig3.Data.upgrades;
import com.example.data1700oblig3.repository.NewRepository;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/API/Upgrades")

public class NewControllers {
    private final NewRepository newRepository;
    public NewControllers(NewRepository newRepository) {
        this.newRepository = newRepository;
    }

    @GetMapping
    public List<upgrades> getTheClicker() { return theClickerNewRepo.getTheClicker();}

    //jeg er usikker på mhvordan jeg lager de andre metode jeg må ha for å bruke de ulike dataene

}
