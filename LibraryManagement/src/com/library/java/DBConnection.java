package com.library.java;

import java.sql.*;

public class DBConnection {
	private static final String URL="jdbc:mysql://localhost:3306/library?allowPublicKeyRetrieval=true&useSSL=false";
	private static final String user="root";
	private static final String password="Mkirankumar@2";
	
	public static Connection getConnection() {
		Connection conn=null;
		
		try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
	    	  conn=DriverManager.getConnection(URL,user,password);
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		return conn;
		
	}

}
