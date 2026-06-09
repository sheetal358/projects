package com.assetmanagement.ui;

import com.assetmanagement.dao.AssetDAO;
import com.assetmanagement.model.Asset;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportView extends Application {
    private AssetDAO assetDAO = new AssetDAO();

    public void start(Stage primaryStage) {
        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color: #f4f4f4;");
        primaryStage.setMaximized(true);

        // Title
        Label titleLabel = new Label("Asset Management System");
        titleLabel.setFont(Font.font("Arial", 24));
        titleLabel.setTextFill(Color.DARKBLUE);
        borderPane.setTop(titleLabel);

        // Dashboard Layout
        GridPane dashboard = createDashboard();
        borderPane.setCenter(dashboard);

        // Scene and Stage
        Scene scene = new Scene(borderPane);
        primaryStage.setTitle("Asset Management Dashboard");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Load initial assets and populate charts
        loadCharts();
    }

    private GridPane createDashboard() {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        // Create charts
        LineChart<String, Number> lineChart = createLineChart();
        PieChart pieChart = createPieChart();
        BarChart<String, Number> barChart = createBarChart();

        // Add charts to the dashboard
        gridPane.add(lineChart, 0, 0);
        gridPane.add(pieChart, 1, 0);
        gridPane.add(barChart, 0, 1, 2, 1); // Span bar chart across two columns

        return gridPane;
    }

    private LineChart<String, Number> createLineChart() {
        NumberAxis yAxis = new NumberAxis();
        CategoryAxis xAxis = new CategoryAxis();
        LineChart<String, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Asset Trends Over Time");
        xAxis.setLabel("Time (Days)");
        yAxis.setLabel("Number of Assets");

        return lineChart;
    }

    private PieChart createPieChart() {
        PieChart pieChart = new PieChart();
        pieChart.setTitle("Asset Status Distribution");

        return pieChart;
    }

    private BarChart<String, Number> createBarChart() {
        NumberAxis yAxis = new NumberAxis();
        CategoryAxis xAxis = new CategoryAxis();
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Assets by Type");
        xAxis.setLabel("Asset Type");
        yAxis.setLabel("Number of Assets");

        return barChart;
    }

    private void loadCharts() {
        // Fetch all assets from the DAO
        List<Asset> assets = assetDAO.getAllAssets();
        System.out.println("Retrieved Assets: " + assets); // Debug: print fetched assets

        // Process and populate the charts
        populateLineChart(assets);
        populatePieChart(assets);
        populateBarChart(assets);
    }

    private void populateLineChart(List<Asset> assets) {
        LineChart<String, Number> lineChart = createLineChart();
        lineChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Assets Over Time");

        // Example processing: count assets over time (using index as time)
        for (int i = 0; i < assets.size(); i++) {
            series.getData().add(new XYChart.Data<>(String.valueOf(i + 1), i + 1));
        }

        lineChart.getData().add(series);
    }

    private void populatePieChart(List<Asset> assets) {
        PieChart pieChart = createPieChart();
        pieChart.getData().clear();

        // Group assets by status and count them
        Map<String, Long> statusCount = assets.stream()
                .collect(Collectors.groupingBy(Asset::getStatus, Collectors.counting()));

        // Add data to PieChart
        for (Map.Entry<String, Long> entry : statusCount.entrySet()) {
            pieChart.getData().add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }
    }

    private void populateBarChart(List<Asset> assets) {
        BarChart<String, Number> barChart = createBarChart();
        barChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Asset Count");

        // Group assets by type and count them
        Map<String, Long> typeCount = assets.stream()
                .collect(Collectors.groupingBy(Asset::getType, Collectors.counting()));

        // Add data to BarChart
        for (Map.Entry<String, Long> entry : typeCount.entrySet()) {
            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }

        barChart.getData().add(series);
    }

    public VBox getReportContent() {
        // Create a VBox to hold the entire report content
        VBox reportContent = new VBox(10); // Set spacing between items
        reportContent.setPadding(new Insets(10)); // Add padding around the content
        reportContent.setStyle("-fx-background-color: #F5F5F5;");

        // Add charts directly to the VBox
        reportContent.getChildren().addAll(
            createLineChart(),
            createPieChart(),
            createBarChart()
        );

        // Call loadCharts to ensure the charts have data
        loadCharts();

        return reportContent;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
