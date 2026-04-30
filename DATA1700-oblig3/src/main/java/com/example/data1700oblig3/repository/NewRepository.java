//importerer alle pakkene jeg skal bruke
package com.example.data1700oblig3.repository;

import com.example.data1700oblig3.Data.upgrades;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository //lagrer data
public class TheClickerNewRepo {
    @Autowired
    private JdbcTemplate Jt_database; //her skjer sql spøringene

    public List <upgrades> getUpgrades() {
        //lager en string for sql
        String query_sql = "select * from upgrade"; //her sendes det til databasen
        return Jt_database.query(query_sql, new BeanPropertyRowMapper<>(upgrades.class));
    }
//lager en metodene
    public void savingUpgrade(upgrades UP) {
        Jt_database.update("insert into upgrades")


    }
    public void updatingUpgrade(){
        Jt_database.update("update Upgrades")


    }
    public void deletingUpgrade(upgrades UP){
        Jt_database.update("delete from upgrades")
    }



}

