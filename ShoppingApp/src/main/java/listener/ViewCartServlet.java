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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/viewcart")
public class ViewCartServlet extends HttpServlet {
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
		List<Integer> products = (List<Integer>)session.getAttribute("cart");
		if(products == null) {
			out.print("<p> Cart is empty </p>");
		}
		else {
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			try {
				float total = 0;
				ps = con.prepareStatement("select * from product where p_id = ?");
				out.print("<table border='1'>");
				for(int pid : products) {
					ps.setInt(1, pid);
					rs = ps.executeQuery();
					rs.next();
					out.print("<tr>");
					out.print("<td>"+rs.getString(2)+"</td>");
					out.print("<td>"+rs.getString(3)+"</td>");
					out.print("<td>"+rs.getFloat(4)+"</td>");
					total += rs.getFloat(4);
					out.print("</tr>");
				}
				out.print("<tr>");
				out.print("<td colspan='2'> Total Price </td>");
				out.print("<td>"+total+"</td>");
				out.print("</tr>");
				out.print("</table>");
				request.getSession().setAttribute("total", total);
				out.print("<br/> <a href='home'> Go back for further selection </a>");
				out.print("<br/> <a href='confirmcart'> Confirm Cart </a>");
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			finally {
				try {
					if(rs!=null)rs.close();
					if(ps!=null) ps.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		}
			

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
