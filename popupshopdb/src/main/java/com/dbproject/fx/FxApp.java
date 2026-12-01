package com.dbproject.fx;

import com.dbproject.dao.StoreDao;
import com.dbproject.dao.TransactionDao;
import com.dbproject.model.Store;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class FxApp extends Application {
    
    private final StoreDao storeDao = new StoreDao();
    private final TransactionDao transactionDao = new TransactionDao();

    private final TableView<Store> storeTable = new TableView<>();
    private final ComboBox<String> cityBox = new ComboBox<>();

    private final TextField cityField = new TextField();

    @Override
    public void start(Stage stage){
        Button searchButton = new Button("Search");
        HBox top = new HBox(10, new Label("City:"), cityBox, searchButton);
        top.setAlignment(Pos.CENTER_LEFT);

        storeTable.getColumns().add(column("Store ID", e -> String.valueOf(e.storeId())));
        storeTable.getColumns().add(column("Street Address", e -> e.streetAddress()));
        storeTable.getColumns().add(column("City", e -> e.city()));
        storeTable.getColumns().add(column("State", e -> e.state()));
        storeTable.getColumns().add(column("Zip Code", e -> e.zipCode()));
        storeTable.getColumns().add(column("Lease Start Date", e -> e.leaseStartDate().toString()));
        storeTable.getColumns().add(column("Lease End Date", e -> e.leaseEndDate().toString()));
        storeTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        searchButton.setOnAction(e -> {
            String selectedCity = cityBox.getValue();
            try {
                if (selectedCity != null && !selectedCity.isEmpty()) {
                    storeTable.getItems().setAll(storeDao.getStoresByCity(selectedCity));
                } else {
                    storeTable.getItems().setAll(storeDao.getAllStores());
                }
            } catch (Exception ex) {
                showError(ex);
            }
        });

        BorderPane root = new BorderPane(storeTable, top, null, null, null);
        BorderPane.setMargin(storeTable, new Insets(10));
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Store Directory");
        stage.setScene(scene);
        stage.show();
    }

    /** Helper: makes one table column that shows text taken from an Store. */
    private TableColumn<Store, String> column(String title,
                                                 java.util.function.Function<Store, String> getter) {
        TableColumn<Store, String> col = new TableColumn<>(title);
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
