package listener;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/getproducts")
public class GetProductsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection con;

	public void init(ServletConfig config) throws ServletException {
		con = (Connection)config.getServletContext().getAttribute("connection");
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		int cid = Integer.parseInt(request.getParameter("catid"));
		PreparedStatement ps = null;
		ResultSet rs = null;
		RequestDispatcher rd = request.getRequestDispatcher("/header");
		rd.include(request, response);
		try {
			ps = con.prepareStatement("select * from product where cat_id = ?");
			ps.setInt(1, cid);
			rs = ps.executeQuery();
			out.print("<form action='addtocart' >");
			out.print("Select product : ");
			out.print("<select name='selectedproduct'>");
			while(rs.next()) {
				out.print("<option value='"+rs.getInt(1)+"'> "+rs.getString(2)+"</option>");
			}
			//<option value='1'>let us c</option>
			out.print("</select> <br/>");
			out.print("<input type='submit' value='Add To Cart' /> <br/>");
			out.print("</form>");
			
			//   /ShoppingApp/addtocart?selectedproduct=1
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

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
