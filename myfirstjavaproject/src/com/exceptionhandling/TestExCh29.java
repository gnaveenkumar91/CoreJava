package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestExCh29 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException, InterruptedException {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		try {
			// step1: Loading the Driver class
//			Class.forName("com.exceptionhandling.TestExCh29");
//			 System.out.println("TestExCh29 class has been loaded successfully");
			// Returns the Class object associated with the class or interface with the
			// given string name
			// Reflection API:Loading the classes from secondary memory to primary memory
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loading successfully");
			// step2: Establish the connection to SQL
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch65", "root", "root");
			System.out.println("successfully connected to db");
			// step3:Create a statement Object to communicate with SQL
			// creates a statement object for sending SQL statement to the db
			stmt = con.createStatement();

			// step4:Create a ResultSet to read the data from SQL
			String sql = "select * from student ";
			rs = stmt.executeQuery(sql);
			// moves the cursor forward one row from its current position
			while (rs.next()) {
				System.out.println(rs.getInt(1));
				System.out.println(rs.getString(2));
				System.out.println(rs.getInt(3));
				System.out.println("--------------------");
			}
		}catch (SQLException e) {
		    System.out.println("Exception handled!");
		    System.out.println(e.getMessage());
		}
		// step5:closing the connection
		finally {
		    try {
		        if (rs != null) rs.close();
		        if (stmt != null) stmt.close();
		        if (con != null) con.close();
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}
		
		System.out.println("main method ended");

	}

}
