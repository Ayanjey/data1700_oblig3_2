package com.example.data1700oblig3.Data;

public class upgrades { //lager klassen upgrades

    //kolonnene i databasen får navn:
    private Long ID;
    private String dataName;
    private int thePrice;
    private int Value;

    //lager kontruktøren som er tom for å bruke jbcd
    public upgrades() {}

    //her henter vi verdien med get, og setter verdien med set.
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getDataName() {return dataName;}
    public void setDataName(String dataName) {this.dataName = dataName;}

    public int getThePrice() {return thePrice;}
    public void setThePrice(int thePrice) {this.thePrice = thePrice;}

    public int getValue() {return Value;}
    public void setValue(int value) {this.Value = value;}



}
