package com.dbproject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.dbproject.Database;
import com.dbproject.model.Store;

public class StoreDao {
    
    private static final String SELECT_BASE = "SELECT Store_ID, Street_Address, City, State, Zip_Code, Lease_Start_Date, Lease_End_Date FROM stores";

    //Reads all entries from the Store table and returns them as a list.
    public List<Store> getAllStores() throws SQLException {
        List<Store> stores = new ArrayList<>();

        String query = SELECT_BASE + " ORDER BY Store_ID";

        try(Connection connection = Database.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery()) {
            stores = readStores(resultSet);
        } catch (SQLException e) {
            e.getMessage();
        }

        return stores;
    }

    //Searches for stores in the database by city and returns them as a list.
    public List<Store> getStoresByCity(String city) throws SQLException {
        List<Store> stores = new ArrayList<>();

        String query = SELECT_BASE + " WHERE City = ? ORDER BY Store_ID";

        try(Connection connection = Database.getConnection();
            PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, city);
            try (ResultSet resultSet = statement.executeQuery()) {
                stores = readStores(resultSet);
            }
        } catch (SQLException e) {
            e.getMessage();
        }

        return stores;
    }

    private List<Store> readStores(ResultSet resultSet) throws SQLException {
        List<Store> result = new ArrayList<>();
        while (resultSet.next()) {
            int storeId = resultSet.getInt("Store_ID");
            String streetAddress = resultSet.getString("Street_Address");
            String city = resultSet.getString("City");
            String state = resultSet.getString("State");
            String zipCode = resultSet.getString("Zip_Code");
            LocalDate leaseStartDate = resultSet.getDate("Lease_Start_Date").toLocalDate();
            LocalDate leaseEndDate = resultSet.getDate("Lease_End_Date").toLocalDate();

            Store store = new Store(storeId, streetAddress, city, state, zipCode, leaseStartDate, leaseEndDate);
            result.add(store);
        }
        return result;
    }

    //Creates a new store entry in the database.
    public void insertStore(String streetAddress, String city, String state, String zipCode, LocalDate leaseStartDate, LocalDate leaseEndDate) throws SQLException {
        String query = "INSERT INTO stores (Street_Address, City, State, Zip_Code, Lease_Start_Date, Lease_End_Date) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, streetAddress);
            statement.setString(2, city);
            statement.setString(3, state);  
            statement.setString(4, zipCode);
            statement.setDate(5, java.sql.Date.valueOf(leaseStartDate));
            statement.setDate(6, java.sql.Date.valueOf(leaseEndDate));
            statement.executeUpdate();
        }
    }

    //Updates an existing store entry in the database.
    public void updateStore(int storeId, String streetAddress, String city, String state, String zipCode, LocalDate leaseStartDate, LocalDate leaseEndDate) throws SQLException {
        String query = "UPDATE stores SET Street_Address = ?, City = ?, State = ?, Zip_Code = ?, Lease_Start_Date = ?, Lease_End_Date = ? WHERE Store_ID = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, streetAddress);
            statement.setString(2, city);
            statement.setString(3, state);
            statement.setString(4, zipCode);
            statement.setDate(5, java.sql.Date.valueOf(leaseStartDate));
            statement.setDate(6, java.sql.Date.valueOf(leaseEndDate));
            statement.setInt(7, storeId);
            statement.executeUpdate();
        }
    }

    //Deletes a store entry from the database, given its ID.
    public void deleteStore(int storeId) throws SQLException {
        String query = "DELETE FROM stores WHERE Store_ID = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, storeId);
            statement.executeUpdate();
        }
    }

    //Reads all store entries, selecting only unique cities, returning them as an alphabetically sorted list.
    public List<String> getAllCities() throws SQLException {
        List<String> cities = new ArrayList<>();

        String query = "SELECT DISTINCT City FROM stores ORDER BY City";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                cities.add(resultSet.getString("City"));
            }
        } catch (SQLException e) {
            e.getMessage();
        }
        return cities;
    }


}
