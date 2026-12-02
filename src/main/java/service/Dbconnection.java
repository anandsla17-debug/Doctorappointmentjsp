package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection {

	String url="jdbc:mysql://localhost:3306/doctorappointment";
	String username="root";
	String password="admin";
	
	public Connection dbconnection() {
		Connection conn=null; //=>empty
		try {
			 Class.forName("com.mysql.cj.jdbc.Driver"); // =>driver location map
			  conn=DriverManager.getConnection(url, username, password);//key 
		}catch (SQLException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		return conn;
	}
	
//	public static void main(String[] args) {
//		Dbconnection dbconnection=new Dbconnection();
//		System.out.println(dbconnection.dbconnection());
//	}
}
