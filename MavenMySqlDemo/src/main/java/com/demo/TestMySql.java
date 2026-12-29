package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestMySql {

	  public static void main(String[] args) {
		  try {
			  Class.forName("com.mysql.cj.jdbc.Driver");
			  
			  Connection con = DriverManager.getConnection( 
				    "jdbc:mysql://localhost:3306/shoppingdb" , "root" , "root"	  
			  );
					  
			  
			  System.out.println("Mysql Connection Successfully");
			  
			  con.close();
			  
		  }catch(Exception e) {
			  System.out.println(e);
		  }
	  }
}
