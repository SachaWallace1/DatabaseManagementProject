package com.dbproject.fx;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.dbproject.dao.StoreDao;
import com.dbproject.dao.TransactionDao;
import com.dbproject.model.Store;
import com.dbproject.model.Transaction;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FxApp extends Application {
    
    private final StoreDao storeDao = new StoreDao();
    private final TransactionDao transactionDao = new TransactionDao();

    private final TableView<Store> storeTable = new TableView<>();
    private final TableView<Transaction> transactionTable = new TableView<>();
    private final ComboBox<String> cityBox = new ComboBox<>();
    private final ComboBox<String> storeIdBox = new ComboBox<>();

    //Store Tab input fields
    private final TextField st_storeIdField = new TextField();
    private final TextField st_streetAddressField = new TextField();
    private final TextField st_stateField = new TextField();
    private final TextField st_zipCodeField = new TextField();
    private final TextField st_cityAddField = new TextField();
    private final DatePicker st_leaseStartDatePicker = new DatePicker();
    private final DatePicker st_leaseEndDatePicker = new DatePicker();

    //Transaction Tab input fields
    private final TextField tt_transactionIdField = new TextField();
    private final TextField tt_employeeIdField = new TextField();
    private final TextField tt_storeIdField = new TextField();
    private final TextField tt_totalAmountField = new TextField();
    private final DatePicker tt_transactionDatePicker = new DatePicker();
    private final TextField tt_transactionTimeField = new TextField();
    


    @Override
    public void start(Stage stage){
        Tab storeTab = getStoreTab();
        Tab transactionTab = getTransactionTab();

        TabPane root = new TabPane(storeTab, transactionTab);

        Scene scene = new Scene(root, 1000, 600);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("Spirit Halloween DBMS");
        stage.setScene(scene);
        stage.show();
    }

    //Creates the Tab containing the store table and its search/CRUD functionality.
    private Tab getStoreTab() {
        //Top: search by city
        Button searchButton = new Button("Search");
        HBox top = new HBox(10, new Label("City:"), cityBox, searchButton);
        top.setAlignment(Pos.CENTER_LEFT);


        //Center: table containing stores and their data. 
        storeTable.getColumns().add(column("Store ID", e -> String.valueOf(e.storeId())));
        storeTable.getColumns().add(column("Street Address", e -> e.streetAddress()));
        storeTable.getColumns().add(column("City", e -> e.city()));
        storeTable.getColumns().add(column("State", e -> e.state()));
        storeTable.getColumns().add(column("Zip Code", e -> e.zipCode()));
        storeTable.getColumns().add(column("Lease Start Date", e -> e.leaseStartDate().toString()));
        storeTable.getColumns().add(column("Lease End Date", e -> e.leaseEndDate().toString()));
        storeTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        st_storeIdField.setPromptText("Store ID (For Update/Delete; leave blank for Add)");
        st_streetAddressField.setPromptText("Street Address");
        st_cityAddField.setPromptText("City");
        st_stateField.setPromptText("State");
        st_zipCodeField.setPromptText("Zip Code");
        st_leaseStartDatePicker.setPromptText("Lease Start Date");
        st_leaseEndDatePicker.setPromptText("Lease End Date");

        st_streetAddressField.setPrefWidth(150);
        st_stateField.setPrefWidth(100);
        st_zipCodeField.setPrefWidth(120);
        st_cityAddField.setPrefWidth(120);

        Button addButton = new Button("Add Store");
        Button updateButton = new Button("Update Store");
        Button deleteButton = new Button("Delete Store");
        deleteButton.getStyleClass().add("danger-button");

        HBox inputData = new HBox(10, st_storeIdField, st_streetAddressField, st_cityAddField, st_stateField, st_zipCodeField, st_leaseStartDatePicker, st_leaseEndDatePicker);
        HBox crudButtons = new HBox(10, addButton, updateButton, deleteButton);
        VBox bottom = new VBox(8, inputData, crudButtons);

        bottom.setAlignment(Pos.CENTER_LEFT);

        searchButton.setOnAction(e -> {
            SearchStoreByCity();
        });
        addButton.setOnAction(e -> {
            AddOrUpdateStore();
        });
        updateButton.setOnAction(e -> {
            AddOrUpdateStore();
        });
        deleteButton.setOnAction(e -> {
            DeleteStore();
        });
        storeTable.setOnMouseClicked(e -> {
            getSelectedStoreData();
        });

        loadCities();
        SearchAllStores();

        
        //Create the section holding the store table and its search/CRUD functionality.
        BorderPane storeBorderPane = new BorderPane(storeTable, top, null, bottom, null);
        storeBorderPane.setPadding(new Insets(10));
        BorderPane.setMargin(storeTable, new Insets(10));
        Tab storeTab = new Tab("Store Directory", storeBorderPane);
        storeTab.setClosable(false);
        return storeTab;
    }

    //Creates the Tab containing the transaction table and its search/CRUD functionality.
    private Tab getTransactionTab() {
        //Top: search by Store ID
        Button searchButton = new Button("Search");
        HBox top = new HBox(10, new Label("Store ID:"), storeIdBox, searchButton);
        top.setAlignment(Pos.CENTER_LEFT);


        //Center: table containing transactions and their data.
        transactionTable.getColumns().add(column("Transaction ID", e -> String.valueOf(e.transactionId())));
        transactionTable.getColumns().add(column("Employee ID", e -> String.valueOf(e.employeeId())));
        transactionTable.getColumns().add(column("Store ID", e -> String.valueOf(e.storeId())));
        transactionTable.getColumns().add(column("Total Amount", e -> String.format("$%,.2f", e.totalAmount())));
        transactionTable.getColumns().add(column("Transaction Date & Time", e -> e.transactionDateTime().toString()));
        transactionTable.getColumns().add(column("Employee Name", e -> e.employeeName()));
        transactionTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        tt_transactionIdField.setPromptText("Transaction ID (For Update/Delete; leave blank for Add)");
        tt_employeeIdField.setPromptText("Employee ID");
        tt_storeIdField.setPromptText("Store ID");
        tt_totalAmountField.setPromptText("Total Amount");
        tt_transactionDatePicker.setPromptText("Transaction Date");
        tt_transactionTimeField.setPromptText("Transaction Time (HH:MM:SS)");

        tt_transactionIdField.setPrefWidth(100);
        tt_employeeIdField.setPrefWidth(100);
        tt_storeIdField.setPrefWidth(100);
        tt_totalAmountField.setPrefWidth(120);
        tt_transactionDatePicker.setPrefWidth(120);
        tt_transactionTimeField.setPrefWidth(120);

        Button addButton = new Button("Add Transaction");
        Button updateButton = new Button("Update Transaction");
        Button deleteButton = new Button("Delete Transaction");
        deleteButton.getStyleClass().add("danger-button");

        HBox inputData = new HBox(10, tt_transactionIdField, tt_employeeIdField, tt_storeIdField, tt_totalAmountField, tt_transactionDatePicker, tt_transactionTimeField);
        HBox crudButtons = new HBox(10, addButton, updateButton, deleteButton);
        VBox bottom = new VBox(8, inputData, crudButtons);

        bottom.setAlignment(Pos.CENTER_LEFT);

        searchButton.setOnAction(e -> {
            SearchTransactionByStoreId();
        });
        addButton.setOnAction(e -> {
            AddOrUpdateTransaction();
        });
        updateButton.setOnAction(e -> {
            AddOrUpdateTransaction();
        });
        deleteButton.setOnAction(e -> {
            DeleteTransaction();
        });
        transactionTable.setOnMouseClicked(e -> {
            getSelectedTransactionData();
        });

        loadStoreIDs();
        SearchAllTransactions();

        
        //Create the section holding the store table and its search/CRUD functionality.
        BorderPane transactionBorderPane = new BorderPane(transactionTable, top, null, bottom, null);
        transactionBorderPane.setPadding(new Insets(10));
        BorderPane.setMargin(transactionTable, new Insets(10));
        Tab transactionTab = new Tab("Transaction Directory", transactionBorderPane);
        transactionTab.setClosable(false);
        return transactionTab;
    }

    private void getSelectedStoreData() {
        Store selectedStore = storeTable.getSelectionModel().getSelectedItem();
        if (selectedStore != null) {
            st_storeIdField.setText(String.valueOf(selectedStore.storeId()));
            st_streetAddressField.setText(selectedStore.streetAddress());
            st_cityAddField.setText(selectedStore.city());
            st_stateField.setText(selectedStore.state());
            st_zipCodeField.setText(selectedStore.zipCode());
            st_leaseStartDatePicker.setValue(selectedStore.leaseStartDate());
            st_leaseEndDatePicker.setValue(selectedStore.leaseEndDate());
        }
    }

    private void getSelectedTransactionData() {
        Transaction selectedTransaction = transactionTable.getSelectionModel().getSelectedItem();
        if (selectedTransaction != null) {
            tt_transactionIdField.setText(String.valueOf(selectedTransaction.transactionId()));
            tt_employeeIdField.setText(String.valueOf(selectedTransaction.employeeId()));
            tt_storeIdField.setText(String.valueOf(selectedTransaction.storeId()));
            tt_totalAmountField.setText(String.valueOf(selectedTransaction.totalAmount()));

            //Split combined DateTime
            LocalDateTime transactionDateTime = selectedTransaction.transactionDateTime();
            tt_transactionDatePicker.setValue(transactionDateTime.toLocalDate());
            tt_transactionTimeField.setText(transactionDateTime.toLocalTime().toString());
        }
    }

    private void SearchAllTransactions() {
        try {
            transactionTable.getItems().setAll(transactionDao.getAllTransactions());
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void SearchAllStores() {
        try {
            storeTable.getItems().setAll(storeDao.getAllStores());
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void SearchStoreByCity() {
        String selectedCity = cityBox.getValue();
        try {
            if (selectedCity != null && !selectedCity.isEmpty() && !selectedCity.equals("All cities")) {
                storeTable.getItems().setAll(storeDao.getStoresByCity(selectedCity));
            } else {
                storeTable.getItems().setAll(storeDao.getAllStores());
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void SearchTransactionByStoreId() {
        String selectedStoreId = storeIdBox.getValue();
        try {
            if (selectedStoreId != null && !selectedStoreId.isEmpty() && !selectedStoreId.equals("All stores")) {
                int storeId = Integer.parseInt(selectedStoreId.split(" - ")[0]);
                transactionTable.getItems().setAll(transactionDao.getTransactionsAtStoreID(storeId));
            } else {
                transactionTable.getItems().setAll(transactionDao.getAllTransactions());
            }
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void AddOrUpdateStore(){
        try {
            //Collect input
            String tempStoreId = st_storeIdField.getText();
            String streetAddress = st_streetAddressField.getText();
            String city = st_cityAddField.getText();
            String state = st_stateField.getText();
            String zipCode = st_zipCodeField.getText();
            LocalDate leaseStartDate = st_leaseStartDatePicker.getValue();
            LocalDate leaseEndDate = st_leaseEndDatePicker.getValue();

             //Normalize input
            streetAddress = streetAddress.trim();
            city = city.trim();
            state = state.trim().toUpperCase();
            zipCode = zipCode.trim();
            tempStoreId = tempStoreId.trim();

            //Validate all required fields are filled in.
            if (streetAddress.isEmpty() || city.isEmpty() || state.isEmpty() || zipCode.isEmpty() || leaseStartDate == null || leaseEndDate == null) {
                showMessage("Please fill in all fields.");
                return;
            }

            //Ensure lease start date is not after lease end date, and input is filled.
            if(leaseStartDate != null && leaseEndDate != null && leaseStartDate.isAfter(leaseEndDate)) {
                showMessage("Lease start date cannot be after lease end date.");
                return;
            }

            //Ensure storeID is an integer if entered.
            if(!tempStoreId.trim().isEmpty() && !tempStoreId.matches("[0-9]+")) {
                showMessage("Store ID must be a valid integer.");
                return;
            }
            //Parse now that input is validated.
            int storeId = tempStoreId.isEmpty() ? 0 :Integer.parseInt(tempStoreId);

            //Validate zip code length/format (5 or 9 digits)
            if(!zipCode.matches("\\d{5}")  && !zipCode.matches("\\d{9}")) {
                showMessage("Zip code must be 5 or 9 digits. Do not include a dash.");
                return;
            }

            //Validate state is 2 letters.
            if(!state.matches("[A-Za-z]{2}")) {
                showMessage("State must be 2 letters.");
                return;
            }

            //Update or Add store based on whether an ID is present.
            if (storeId == 0) {
                // Adding a new store
                storeDao.insertStore(streetAddress, city, state, zipCode, leaseStartDate, leaseEndDate);
            } else {
                // Updating an existing store
                storeDao.updateStore(storeId, streetAddress, city, state, zipCode, leaseStartDate, leaseEndDate);
            }

            //Clear the input fields after adding/updating the store
            st_storeIdField.clear();
            st_streetAddressField.clear();
            st_cityAddField.clear();
            st_stateField.clear();
            st_zipCodeField.clear();
            st_leaseStartDatePicker.setValue(null);
            st_leaseEndDatePicker.setValue(null);

            //Refresh store table and filter box to reflect newly added/changed entry
            SearchAllStores();
            loadCities();
            loadStoreIDs();
            
        } catch (Exception e) {
            showError(e);
        }
    }

    private void AddOrUpdateTransaction(){
        try {
            //Collect input
            String tempTransactionId = tt_transactionIdField.getText();
            String tempEmployeeId = tt_employeeIdField.getText();
            String tempStoreId = tt_storeIdField.getText();
            String tempTotalAmount = tt_totalAmountField.getText();
            LocalDate transactionDate = tt_transactionDatePicker.getValue();
            String transactionTime = tt_transactionTimeField.getText();

            //Normalize input
            tempTransactionId = tempTransactionId.trim();
            tempEmployeeId = tempEmployeeId.trim();
            tempStoreId = tempStoreId.trim();
            tempTotalAmount = tempTotalAmount.trim();
            transactionTime = transactionTime.trim();

            int transactionId = tempTransactionId.isEmpty() ? 0 : Integer.parseInt(tempTransactionId);
            int employeeId = Integer.parseInt(tempEmployeeId);
            int storeId = Integer.parseInt(tempStoreId);
            double totalAmount = Double.parseDouble(tempTotalAmount);

            //Ensure positive total transaction amount.
            if (totalAmount < 0) {
                showMessage("Total amount cannot be negative.");
                return;
            }

            //Validate all required fields are filled in.
            if (transactionDate == null || transactionTime.isEmpty()) {
                showMessage("Please fill in both the date and time for the transaction.");
                return;
            }

            //Validate required foreign keys are filled in. 
            if(employeeId <= 0 || storeId <= 0) {
                showMessage("Employee ID and Store ID must be positive integers, matching with existing records.");
                return;
            }

            // Combine date and time into LocalDateTime, validate the format of time input.
            LocalDateTime transactionDateTime;
            try {
                transactionDateTime = LocalDateTime.of(transactionDate, java.time.LocalTime.parse(transactionTime));
            } catch (Exception e) {
                showMessage("Invalid time format. Please use HH:MM:SS format.");
                return;
            }


            //Update or Add store based on whether an ID is present.
            if(transactionId == 0) {
                // Adding a new transaction
                transactionDao.insertTransaction(employeeId, storeId, totalAmount, transactionDateTime);
            } else {
                // Updating an existing transaction
                transactionDao.updateTransaction(transactionId, employeeId, storeId, totalAmount, transactionDateTime);
            }

            //Clear the input fields after adding/updating the transaction
            tt_transactionIdField.clear();
            tt_employeeIdField.clear();
            tt_storeIdField.clear();
            tt_totalAmountField.clear();
            tt_transactionDatePicker.setValue(null);
            tt_transactionTimeField.clear();

            //Refresh transaction table and filter box to reflect newly added/changed entry
            SearchAllTransactions();
            loadStoreIDs();

        } catch (NumberFormatException e) {
            showMessage("Please ensure that Transaction ID, Employee ID, Store ID, and Total Amount are valid numbers.");
        } catch (Exception e) {
            showError(e);
        }
    }

    private void DeleteStore(){
        try {

            String tempStoreId = st_storeIdField.getText();
            if (tempStoreId.isEmpty() || !tempStoreId.matches("[0-9]+")) {
                showMessage("Please enter a valid Store ID to delete.");
                return;
            }

            int storeId = Integer.parseInt(tempStoreId.trim());
            storeDao.deleteStore(storeId);

            //Clear the input fields after deleting the store
            st_storeIdField.clear();
            st_streetAddressField.clear();
            st_cityAddField.clear();
            st_stateField.clear();
            st_zipCodeField.clear();
            st_leaseStartDatePicker.setValue(null);
            st_leaseEndDatePicker.setValue(null);

            //Refresh store table and filter box to reflect deleted entry
            SearchAllStores();
            loadCities();
            loadStoreIDs();

        } catch (Exception e) {
            showError(e);
        }
    }

    private void DeleteTransaction(){
        try {
            String tempTransactionId = tt_transactionIdField.getText();
            if (tempTransactionId.isEmpty() || !tempTransactionId.matches("[0-9]+")) {
                showMessage("Please enter a valid Transaction ID to delete.");
                return;
            }

            int transactionId = Integer.parseInt(tempTransactionId.trim());
            transactionDao.deleteTransaction(transactionId);

            //Clear the input fields after deleting the transaction
            tt_transactionIdField.clear();
            tt_employeeIdField.clear();
            tt_storeIdField.clear();
            tt_totalAmountField.clear();
            tt_transactionDatePicker.setValue(null);
            tt_transactionTimeField.clear();

            //Refresh transaction table to reflect deleted entry
            SearchAllTransactions();
            loadStoreIDs();

        } catch (Exception e) {
            showError(e);
        }
    }

    private void loadCities() {
        try {
            cityBox.getItems().clear();
            cityBox.getItems().add("All cities");
            List<String> cities = storeDao.getAllCities();
            for (String city : cities) {
                cityBox.getItems().add(city);
            }

            cityBox.getSelectionModel().selectFirst();
        }
        catch (Exception ex) {
            showError(ex);
        }
    }

    private void loadStoreIDs() {
        try {
            storeIdBox.getItems().clear();
            storeIdBox.getItems().add("All stores");
            List<Store> stores = storeDao.getAllStores();
            for (Store store : stores) {
                storeIdBox.getItems().add(store.storeId() + " - " + store.streetAddress());
            }

            storeIdBox.getSelectionModel().selectFirst();
        }
        catch (Exception ex) {
            showError(ex);
        }
    }

    /** Helper: makes one table column that shows text taken from an entry of the table. */
    private <T> TableColumn<T, String> column(String title,
                                                 java.util.function.Function<T, String> getter) {
        TableColumn<T, String> col = new TableColumn<>(title);
        col.setCellValueFactory(cell -> new SimpleStringProperty(getter.apply(cell.getValue())));
        return col;
    }

     private void showMessage(String text) {
        new Alert(Alert.AlertType.INFORMATION, text).showAndWait();
    }

    private void showError(Exception ex) {
        Alert alert = new Alert(Alert.AlertType.ERROR, ex.getMessage());
        alert.setHeaderText("Database error");
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
