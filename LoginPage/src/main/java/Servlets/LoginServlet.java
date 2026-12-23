//package Servlets;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//
//@WebServlet(name = "LoginServlets", urlPatterns = { "/LoginServlets" })
//public class LoginServlet extends HttpServlet {
//	
//
//	
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		
//		  // Redirect GET requests to login page
//        response.sendRedirect("login.html");
//	}
//
//	
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		doGet(request, response);
//	}
//
//}

package Servlets;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class LoginServlet extends HttpServlet {

    public void doGet(HttpServletRequest req,
                      HttpServletResponse res)
                      throws IOException {

        res.setContentType("text/html");

        PrintWriter out = res.getWriter();

        String user = req.getParameter("userid");
        String pass = req.getParameter("password");

        out.println("<html><body>");

        if ("admin".equals(user) && "123".equals(pass)) {

            out.println("<h2>Login Successful!</h2>");

        } else {

            out.println("<h2>Login Failed!</h2>");

        }

        out.println("</body></html>");
    }
}
