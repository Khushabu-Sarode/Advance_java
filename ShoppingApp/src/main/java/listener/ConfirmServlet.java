package listener;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import entities.User;

@WebServlet("/confirmcart")
public class ConfirmServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection con;
	public void init(ServletConfig config) throws ServletException {
		ServletContext ctx = config.getServletContext();
		con = (Connection)ctx.getAttribute("connection");
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		HttpSession session = request.getSession();
		User user = (User)session.getAttribute("loggedinuser");
		String uid = user.getUid();	
		float total = (Float)session.getAttribute("total");
		PreparedStatement ps = null;
		try {
			ps = con.prepareStatement("insert into shopping(user_id, shoppingDate, totalprice) values(?, now() , ?) ");
			ps.setString(1, uid);
			ps.setFloat(2, total);
			int n = ps.executeUpdate();
			if(n == 1) {
				out.print("<p> Order is confirmed </p>");
				//order id show
				out.print("<p> Bill will be mailed at : "+user.getEmail()+"</p>");
				out.print("<p> You will get the notification on : "+user.getContact()+"</p>");
				out.print("<a href='logout'> LOGOUT </a>");
			}
			else {
				//
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(ps!=null) ps.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
