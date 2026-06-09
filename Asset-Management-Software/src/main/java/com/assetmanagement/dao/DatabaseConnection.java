package com.assetmanagement.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

	private static final String DB_URL = "jdbc:mysql://localhost:3306/asset_management_software"; // Replace with your
																									// database URL
	private static final String USER = "root"; // Replace with your database username
	private static final String PASS = "root"; // Replace with your database password

	public static Connection getConnection() {
		Connection connection = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(DB_URL, USER, PASS);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return connection;
	}

}
