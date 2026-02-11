package com.george.model;

public class House{
    private int houseId;
    private String houseName;
    public House(int houseId,String name){
        houseName = name;
        this.houseId=houseId;
    }
    public String getName(){
        return houseName;
    }
    public int getHouseId(){
        return houseId;
    }
}