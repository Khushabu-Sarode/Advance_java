
package listener;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/addtocart")
public class AddToCartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();

        int pid = Integer.parseInt(
            request.getParameter("selectedproduct"));

        List<Integer> products =
            (List<Integer>) session.getAttribute("cart");

        if (products == null) {
            products = new ArrayList<Integer>();
        }

        products.add(pid);

        session.setAttribute("cart", products);

        out.println("<h2>Product Added Successfully!</h2>");

        out.println("<a href='viewcart'>View Cart</a>");
        out.println("<br/><br/>");

        out.println("<a href='home'>Continue Shopping</a>");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
