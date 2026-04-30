package com.example.data1700oblig3.Data;


public class TheClicker {


    //kolonnene i databasen får navn:
    private Long id;
    private String TheName;
    private int ThePrice;
    private int costValue;

    //her henter vi verdien med get, og setter verdien med set.
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTheName() {return TheName;}
    public void setTheName(String TheName) {this.TheName = TheName;}

    public int getThePrice() {return ThePrice;}
    public void setThePrice(int ThePrice) {this.ThePrice = ThePrice;}

    public int getCostValue() {return costValue;}
    public void setCostValue(int CostValue) {this.costValue = CostValue;}


}
