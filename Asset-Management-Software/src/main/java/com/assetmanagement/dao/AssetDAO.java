package com.assetmanagement.dao;

import com.assetmanagement.model.Asset;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AssetDAO {
    public void createAsset(Asset asset) {
        String query = "INSERT INTO assets (name, type, status, assignedTo) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, asset.getName());
            pstmt.setString(2, asset.getType());
            pstmt.setString(3, asset.getStatus());
            pstmt.setString(4, asset.getAssignedTo());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Asset> getAllAssets() {
        List<Asset> assets = new ArrayList<>();
        String query = "SELECT * FROM assets";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                assets.add(new Asset(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("status"),
                        rs.getString("assignedTo")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return assets;
    }

    public void updateAsset(Asset asset) {
        String query = "UPDATE assets SET name = ?, type = ?, status = ?, assignedTo = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, asset.getName());
            pstmt.setString(2, asset.getType());
            pstmt.setString(3, asset.getStatus());
            pstmt.setString(4, asset.getAssignedTo());
            pstmt.setInt(5, asset.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAsset(int id) {
        String query = "DELETE FROM assets WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
