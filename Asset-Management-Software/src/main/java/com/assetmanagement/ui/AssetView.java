package com.assetmanagement.ui;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.assetmanagement.dao.AssetDAO;
import com.assetmanagement.model.Asset;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
 
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.print.PrinterJob;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class AssetView extends Application {
	
	private ReadAsset readAsset = new ReadAsset(); // Declare an instance variable
    private AssetDAO assetDAO = new AssetDAO();

    
    private TextField searchField = new TextField();
    private Button statusButton = new Button("-");
    private Button uploadButton = new Button("Upload CSV"); // New button for CSV upload

    BorderPane borderPane = new BorderPane();    
    Stage primaryStage;
    
    @Override
    public void start(Stage primaryStage) {
    	
    	this.primaryStage = primaryStage;
    	
        // Set up main layout
       // BorderPane borderPane = new BorderPane();
       // borderPane.setStyle("-fx-background-color: #f4f4f4;");

        // Title
        /*Label titleLabel = new Label("Asset Management System");
        titleLabel.setFont(Font.font("Arial", 24));
        titleLabel.setTextFill(Color.DARKBLUE);
        HBox titleBox = new HBox(titleLabel);
        titleBox.setStyle("-fx-padding: 10; -fx-background-color: #fff;");*/

        // Search bar
       /* HBox searchBox = new HBox(10);
        searchField.setPromptText("Search Assets by Name");
        Button searchButton = new Button("Search");
        searchButton.setOnAction(e -> loadAssets());
        searchBox.getChildren().addAll(searchField, searchButton, uploadButton); // Add uploadButton
        searchBox.setStyle("-fx-padding: 10; -fx-background-color: #fff;");

        // Set action for uploadButton
        uploadButton.setOnAction(e -> uploadCSV());*/

        // Asset Table
        //setupAssetTable();

        // Asset Details Section
        /*VBox detailsBox = new VBox(10);
        detailsBox.setStyle("-fx-padding: 10; -fx-background-color: #fff; -fx-border-radius: 10;");
        detailsBox.getChildren().addAll(
            new Label("Name:"), nameField,
            new Label("Type:"), typeField,
            new Label("Status :"), statusComboBox,
            new Label("Assigned To:"), assignedToField,
           // createButtonBar()*/
        //);

        // Set layout positions
        /*borderPane.setTop(new VBox(titleBox, searchBox));
        borderPane.setLeft(detailsBox);
        borderPane.setCenter(assetTableView);*/

        // Scene and Stage
        Scene scene = new Scene(borderPane);
        primaryStage.setMaximized(true);
        primaryStage.setTitle("Asset Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    
    }

    private void uploadCSV() { //-working fine
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open CSV File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
        File selectedFile = fileChooser.showOpenDialog(uploadButton.getScene().getWindow());

        if (selectedFile != null) {
            List<Asset> importedAssets = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(selectedFile))) {

            	// Skip the first line (the header)
            	String line = br.readLine(); // This reads the header and skips it

                while ((line = br.readLine()) != null) {
                    String[] values = line.split(",");
                    if (values.length >= 4) {
                        String name = values[1];
                        String type = values[2];
                        String status = values[3];
                        String assignedTo = values[4];
                        importedAssets.add(new Asset(name, type, status, assignedTo));
                    }
                }
                readAsset.refreshAssetList(importedAssets); // Load CSV data into the table
            } catch (IOException e) {
                e.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to load CSV file.");
            }
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
    
    private void addDownloadButtons(VBox assetContent) {
        // Clear previous buttons if any
        assetContent.getChildren().removeIf(node -> node instanceof Button && node.getId() != null && node.getId().startsWith("download"));

        // Create download buttons
        Button downloadExcelButton = new Button("Download Excel");
        Button downloadCSVButton = new Button("Download CSV");
        Button downloadPDFButton = new Button("Download PDF");
        Button printButton = new Button("Print");

        downloadExcelButton.setId("downloadExcel");
        downloadCSVButton.setId("downloadCSV");
        downloadPDFButton.setId("downloadPDF");
        printButton.setId("print");

        // Set actions for each button
        downloadExcelButton.setOnAction(e -> downloadData("excel"));
        downloadCSVButton.setOnAction(e -> downloadData("csv"));
        downloadPDFButton.setOnAction(e -> downloadData("pdf"));
        printButton.setOnAction(e -> printData( assetDAO.getAllAssets()));
        
        HBox hbox = new HBox();
        HBox.setMargin(downloadExcelButton, new Insets(5));
        HBox.setMargin(downloadCSVButton, new Insets(5));
        HBox.setMargin(downloadPDFButton, new Insets(5));
        HBox.setMargin(printButton, new Insets(5));
        hbox.getChildren().addAll(downloadExcelButton, downloadCSVButton, downloadPDFButton, printButton);

        // Add buttons to the asset content
        assetContent.getChildren().add(hbox);
    }

    private void downloadData(String format) {
        // Sample asset data to be exported
       // List<String> assetData = ; //data to be here
        
        FileChooser fileChooser = new FileChooser();
        File file = null;

        switch (format) {
            case "excel":
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel Files", "*.xlsx"));
                file = fileChooser.showSaveDialog(primaryStage);
                if (file != null) {
                    // Logic to write asset data to Excel
                    writeToExcel( assetDAO.getAllAssets(), file);
                }
                break;
            case "csv":
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
                file = fileChooser.showSaveDialog(primaryStage);
                if (file != null) {
                    // Logic to write asset data to CSV
                    writeToCSV( assetDAO.getAllAssets(), file);
                }
                break;
            case "pdf":
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
                file = fileChooser.showSaveDialog(primaryStage);
                if (file != null) {
                    // Logic to write asset data to PDF
                   writeToPDF( assetDAO.getAllAssets(), file);
                }
                break;
        }
    }

    public void writeToExcel(List<Asset> assets, File file) {
        XSSFWorkbook workbook = new XSSFWorkbook(); // Create a workbook instance
        XSSFSheet sheet = workbook.createSheet("Assets"); // Create a sheet

        // Create header row
        XSSFRow headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("Name");
        headerRow.createCell(2).setCellValue("Type");
        headerRow.createCell(3).setCellValue("Status");
        headerRow.createCell(4).setCellValue("Assigned To");

        // Populate data rows
        int rowNum = 1; // Start from the second row (index 1)
        for (Asset asset : assets) {
            XSSFRow row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(asset.getId());
            row.createCell(1).setCellValue(asset.getName());
            row.createCell(2).setCellValue(asset.getType());
            row.createCell(3).setCellValue(asset.getStatus());
            row.createCell(4).setCellValue(asset.getAssignedTo());
        }

        // Auto-size columns for better readability
        for (int i = 0; i < 5; i++) {
            sheet.autoSizeColumn(i);
        }

        // Write to the output file
        try (FileOutputStream fileOut = new FileOutputStream(file)) {
            workbook.write(fileOut);
            System.out.println("Excel file created: " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                workbook.close(); // Close the workbook
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    private void writeToCSV(List<Asset> assetData, File file) {
        try (FileWriter writer = new FileWriter(file)) {
            for (Asset line : assetData) {
                writer.write(line + "\n");
            }
            System.out.println("CSV file created: " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void writeToPDF(List<Asset> assetData, File file) {
        try {
            //PdfWriter writer = new PdfWriter(new FileOutputStream(file));
        	PdfWriter pw = new PdfWriter(file);
            PdfDocument pdfDoc = new PdfDocument(pw);
            Document document = new Document(pdfDoc);

            // Add a title or header for the PDF document
            document.add(new Paragraph("Asset Report").setBold().setFontSize(18));

            // Iterate through assetData and add to the document
            for (Asset asset : assetData) {
                document.add(new Paragraph("ID: " + asset.getId()));
                document.add(new Paragraph("Name: " + asset.getName()));
                document.add(new Paragraph("Type: " + asset.getType()));
                document.add(new Paragraph("Status: " + asset.getStatus()));
                document.add(new Paragraph("Assigned To: " + asset.getAssignedTo()));
                document.add(new Paragraph("\n")); // Add a new line for better formatting
            }

            document.close(); // Close the document
            System.out.println("PDF file created: " + file.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

    private void printData(List<Asset> assetData) {
        // Create a PrinterJob
        PrinterJob printerJob = PrinterJob.createPrinterJob();
        
        if (printerJob != null && printerJob.showPrintDialog(primaryStage)) {
            // Create a VBox to hold the data to be printed
            VBox vbox = new VBox();
            
            // Add a title or header for the printed document
            vbox.getChildren().add(new Text("Asset Report"));
            
            // Add each asset to the VBox
            for (Asset asset : assetData) {
                vbox.getChildren().add(new Text("ID: " + asset.getId()));
                vbox.getChildren().add(new Text("Name: " + asset.getName()));
                vbox.getChildren().add(new Text("Type: " + asset.getType()));
                vbox.getChildren().add(new Text("Status: " + asset.getStatus()));
                vbox.getChildren().add(new Text("Assigned To: " + asset.getAssignedTo()));
                vbox.getChildren().add(new Text("\n")); // Add a new line for better formatting
            }

            // Set the scene for printing
            printerJob.printPage(vbox);
            
            // End the print job
            printerJob.endJob();
            System.out.println("Print functionality is called. Asset data printed.");
        } else {
            System.out.println("Print dialog was canceled.");
        }
    }

   /* private Button createMenuButton(String text, BorderPane borderPane) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: #3B3B3B; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10px;");
        button.setPrefWidth(150);

        button.setOnMouseEntered(e -> button.setEffect(new DropShadow()));
        button.setOnMouseExited(e -> button.setEffect(null));

        // Set action for each button to change center content if needed
        button.setOnAction(event -> {
            // Set the action to change the center content
            // For example:
            System.out.println(text + " button clicked");
        });

        return button;
    }*/

    public VBox getAssetContent() {
        // Create the search box (HBox) for the search functionality and the upload button
        HBox searchBox = new HBox(10);
        searchField.setPromptText("Search Assets by Name");
        Button searchButton = new Button("Search");
        searchButton.setOnAction(e -> readAsset.loadAssets());
        
        // Add the search field, search button, and upload button to the search box
        searchBox.getChildren().addAll(searchField, searchButton, uploadButton);
        searchBox.setStyle("-fx-padding: 10; -fx-background-color: #fff;");

        // Set action for the upload button to handle CSV uploads
        uploadButton.setOnAction(e -> uploadCSV());

        // Set up the asset table columns and configurations for update asset
        readAsset.setupAssetTable();
        
        // Load the assets into the table view -issue
        
        // Create a VBox to hold the entire asset content (search bar, table, and download buttons)
        VBox assetContent = new VBox(10); // Set spacing between items
        assetContent.setPadding(new Insets(10)); // Add padding around the content
        assetContent.setStyle("-fx-background-color: #F5F5F5;");
        //assetContent.setPrefWidth(300);

        // Add the search box and table to the VBox
        //assetContent.getChildren().addAll(searchBox, readAsset.assetTableView);
        assetContent.getChildren().addAll(searchBox, readAsset.loadAssets());
        
        // Add the download buttons (if any) to the VBox
        addDownloadButtons(assetContent);

        return assetContent;
    }	
}
