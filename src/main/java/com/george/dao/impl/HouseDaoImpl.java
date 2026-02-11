package com.george.dao.impl;

import com.george.dao.HouseDao;

import com.george.model.House;
import com.george.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;

public class HouseDaoImpl implements HouseDao {
    public void save(House house) {
        String sql = "insert into house(house_name) values(?)";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, house.getName());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void changeHouseName(String houseName, House house) {
        String sql = "update house set house_name = ? where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, houseName);
            ps.setInt(2, house.getHouseId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public House findByName(String houseName) {
        String sql = "select * from house where house_name = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, houseName);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                throw new RuntimeException("house not found");
            }
            int house_id = rs.getInt(1);
            House house = new House(house_id, houseName);
            return house;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public House findById(int id) {
        String sql = "select * from house where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                throw new RuntimeException("house not found");
            }
            String houseName = rs.getString("house_name");
            House house = new House(id, houseName);
            return house;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(House house) {
        String sql = "update house set house_name = ? where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, house.getName());
            ps.setInt(2, house.getHouseId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteById(int id) {
        String sql = "delete from house where id = ?";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ArrayList<House> findAll() {
        String sql = "select * from house";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            ArrayList<House> houses = new ArrayList<>();
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("house_name");
                House house = new House(id, name);
                houses.add(house);
            }
            return houses;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM house";
        try (Connection connection = DBUtil.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
