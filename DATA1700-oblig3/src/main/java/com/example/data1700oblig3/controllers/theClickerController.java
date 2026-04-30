package com.example.data1700oblig3.controllers;
import com.example.data1700oblig3.Data.upgrades;
import com.example.data1700oblig3.repository.TheClickerNewRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController//kontrollerer nettberket
@RequestMapping//her lages hovedadressen, (localhost)

public class theClickerController {
    @Autowired
    private TheClickerNewRepo theClickerNewRepo;

    @GetMapping
    public List<upgrades> theClicker() { return theClickerNewRepo.getTheClicker();}

   //jeg er usikker på mhvordan jeg lager de andre metode jeg må ha for å bruke de ulike dataene
}
