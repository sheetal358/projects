package com.assetmanagement.ui;

import com.assetmanagement.dao.AssetDAO;
import com.assetmanagement.model.Asset;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ReadAsset {
    private AssetDAO assetDAO; // Change to instance variable
    
    // UI elements
    private TextField nameField = new TextField();
    private TextField typeField = new TextField();
    private ComboBox<String> statusComboBox = new ComboBox<>();
    private TextField assignedToField = new TextField();
    
    // TableView for assets
    TableView<Asset> assetTableView;

    public ReadAsset() {
        assetDAO = new AssetDAO();
        assetTableView = new TableView<>();
        // Populate the status combo box
        statusComboBox.getItems().addAll("Available", "Assigned", "Maintenance");
    }
    
    public void start(Stage primaryStage) {
        setupAssetTable(); // Set up TableView columns
        loadAssets(); // Load assets
    }

    // Load all assets from the database
    public TableView<Asset> loadAssets() {
        List<Asset> assets = assetDAO.getAllAssets();
        return refreshAssetList(assets);
        
    }
    
    public TableView<Asset> refreshAssetList(List<Asset> assets) { //----------------issue is here
       
        System.out.println("Refreshing asset list with " + assets.size() + " before items.");
        assetTableView.getItems().clear();
        
        System.out.println("Refreshing asset list with " + assets.size() + "after items.");
        assetTableView.getItems().addAll(assets);
        return assetTableView;
        
    }

    public void populateDetails(Asset asset) { //update asset
        nameField.setText(asset.getName());
        typeField.setText(asset.getType());
        statusComboBox.setValue(asset.getStatus());
        assignedToField.setText(asset.getAssignedTo());
    }
    
    public void setupAssetTable() { //working
        TableColumn<Asset, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Asset, String> typeColumn = new TableColumn<>("Type");
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));

        TableColumn<Asset, String> statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        TableColumn<Asset, String> assignedToColumn = new TableColumn<>("Assigned To");
        assignedToColumn.setCellValueFactory(new PropertyValueFactory<>("assignedTo"));

        assetTableView.getColumns().addAll(nameColumn, typeColumn, statusColumn, assignedToColumn);
        assetTableView.setPrefHeight(500);
        
        assetTableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        assetTableView.getItems().clear();
        assetTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
            	populateDetails(newValue);		//this is not for populating assets - it is for update asset populating
            } 
        });
    }
}
