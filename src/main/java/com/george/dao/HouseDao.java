package com.george.dao;

import com.george.model.House;

import java.util.ArrayList;

public interface HouseDao {
    public void save(House house);

    public void changeHouseName(String houseName, House house);

    public House findByName(String houseName);

    public ArrayList<House> findAll();

    public int count();
}
