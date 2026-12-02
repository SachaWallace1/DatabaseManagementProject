package com.dbproject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.dbproject.Database;
import com.dbproject.model.Transaction;

public class TransactionDao {
    
    private static final String SELECT_BASE = "SELECT t.Transaction_ID, t.Employee_ID, t.Store_ID, t.Total_Amount, t.Transaction_Date_Time, e.First_Name, e.Last_Name FROM transactions t JOIN employees e ON t.Employee_ID = e.Employee_ID";

    //Reads all entries from the Transaction table and returns them as a list.
    public List<Transaction> getAllTransactions(){
        List<Transaction> transactions = new ArrayList<>();

        String query = SELECT_BASE + " ORDER BY t.Transaction_ID";

        try(Connection connection = Database.getConnection();
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery()) {
            transactions = readTransactions(resultSet);
        } catch (SQLException e) {
            e.getMessage();
        }

        return transactions;
    }

    public List<Transaction> getTransactionsAtStoreID(int storeID) {
        List<Transaction> transactions = new ArrayList<>();

        String query = SELECT_BASE + " WHERE t.Store_ID = ? ORDER BY t.Transaction_ID";

        try(Connection connection = Database.getConnection();
            PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, storeID);
            try (ResultSet resultSet = statement.executeQuery()) {
                transactions = readTransactions(resultSet);
            }
        } catch (SQLException e) {
            e.getMessage();
        }

        return transactions;
    }

    private List<Transaction> readTransactions(ResultSet resultSet) throws SQLException {
        List<Transaction> result = new ArrayList<>();
        while (resultSet.next()) {
            int transactionId = resultSet.getInt("Transaction_ID");
            int storeId = resultSet.getInt("Store_ID");
            int employeeId = resultSet.getInt("Employee_ID");
            double totalAmount = resultSet.getDouble("Total_Amount");
            LocalDateTime saleDateTime = resultSet.getTimestamp("Transaction_Date_Time").toLocalDateTime();
            String employeeName = resultSet.getString("First_Name") + " " + resultSet.getString("Last_Name");

            Transaction transaction = new Transaction(transactionId, employeeId, storeId, totalAmount, saleDateTime, employeeName);
            result.add(transaction);
        }
        return result;
    }

    //Creates a new store entry in the database.
    public void insertTransaction(int employeeId, int storeId, double totalAmount, LocalDateTime transactionDateTime) throws SQLException {
        String query = "INSERT INTO transactions (Employee_ID, Store_ID, Total_Amount, Transaction_Date_Time) VALUES (?, ?, ?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, employeeId);
            statement.setInt(2, storeId);
            statement.setDouble(3, totalAmount);
            statement.setTimestamp(4, java.sql.Timestamp.valueOf(transactionDateTime));
            statement.executeUpdate();
        }
    }

    //Updates an existing transaction entry in the database.
    public void updateTransaction(int transactionId, int employeeId, int storeId, double totalAmount, LocalDateTime transactionDateTime) throws SQLException {
        String query = "UPDATE transactions SET Employee_ID = ?, Store_ID = ?, Total_Amount = ?, Transaction_Date_Time = ? WHERE Transaction_ID = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, employeeId);
            statement.setInt(2, storeId);
            statement.setDouble(3, totalAmount);
            statement.setTimestamp(4, java.sql.Timestamp.valueOf(transactionDateTime));
            statement.setInt(5, transactionId);
            statement.executeUpdate();
        }
    }

    //Deletes a transaction entry given an ID.
    public void deleteTransaction(int transactionId) throws SQLException {
        String query = "DELETE FROM transactions WHERE Transaction_ID = ?";
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, transactionId);
            statement.executeUpdate();
        }
    }

}
