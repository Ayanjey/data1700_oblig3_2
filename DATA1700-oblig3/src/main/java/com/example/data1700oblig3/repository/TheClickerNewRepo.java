//importere alle pakkene jeg skal bruke
package com.example.data1700oblig3.repository;

import com.example.data1700oblig3.Data.upgrades;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public class TheClickerNewRepo {
    @Autowired
    private JdbcTemplate databasen;

    public List<upgrades> getTheClicker() {
        return databasen.query("select * from upgrade", new BeanPropertyRowMapper<>());
    }

    //lager metodene
    public void savingUpgrade(upgrades UP) {
        databasen.update("insert into upgrades");//hente variabler, er usikker på hvordan

    }

    public void updatingUpgrade(upgrades UP) {
        databasen.update("update upgrades");//hente variabler, er usikker på hvordan
    }

    public void deletingUpgrade(upgrades UP) {
        databasen.update("delete from upgrades");
    }
}
