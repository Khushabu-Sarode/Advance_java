package myservlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/visitcount")
public class VisitCountServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		int n = 0;
		Cookie [] allcookies = request.getCookies();
		if(allcookies != null) {
			for(Cookie c : allcookies) {
				if(c.getName().equals("visitcount")) {
					n = Integer.parseInt( c.getValue());
				}
			}
		}
		n++;
		Cookie cookie = new Cookie("visitcount", Integer.toString(n));
		response.addCookie(cookie);
		out.print("Visit count : "+ n );
		out.print("<br/>");
		out.print("<a href='visitcount'> REFRESH </a>");
	}

}
