package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestExCh28 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Connection con = null;
		ResultSet rs = null;
		Statement stmt = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Drive class loading succesufully");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch65", "root", "root");
			System.out.println("successfully connected to db");

			stmt = con.createStatement();

			String sql = "select * from student";
			rs = stmt.executeQuery(sql);
			while (rs.next()) {
				System.out.println(rs.getInt(1));
				System.out.println(rs.getString(2));
				System.out.println(rs.getInt(3));
				System.out.println("--------------------");
			}

		} finally {
			rs.close();
			stmt.close();
			con.close();
		}

		System.out.println("main method ended");

	}
}