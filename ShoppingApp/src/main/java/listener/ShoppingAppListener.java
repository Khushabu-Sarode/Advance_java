package listener;

import java.sql.Connection;
import java.sql.DriverManager;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ShoppingAppListener implements ServletContextListener {
	
	Connection con;

	//app is undeployed
	//close the connection
	public void contextDestroyed(ServletContextEvent sce) {
		try {
			if(con != null)
				con.close();
			System.out.println("Connection closed");
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

	//app is deployed
	//establish the connection
	public void contextInitialized(ServletContextEvent sce)  {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String jdbcurl = "jdbc:mysql://localhost:3306/shoppingdb";
			con = DriverManager.getConnection(jdbcurl, "root", "root");
			System.out.println("Connection established");
			//con should be made available to other servlets
			//ctx level attribute - all servlets & JSP
			ServletContext ctx = sce.getServletContext();
			ctx.setAttribute("connection", con);
			System.out.println("con is set as ctx level attribute");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
