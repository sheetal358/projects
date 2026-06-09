package db;

import java.sql.*;


public class MySqlConnect {

	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/users";
		String username = "root";
		String password = "root";
		
		Connection conn = DriverManager.getConnection(url, username, password);
		String stmt1 = "select * from employees";
		Statement ps = conn.createStatement();
		ResultSet rs = ps.executeQuery(stmt1);
		while(rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getString(3));
		}	

	}

}
