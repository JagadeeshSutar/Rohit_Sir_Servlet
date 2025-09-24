package implicitRequest;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/request")
public class ImplicitRequest extends HttpServlet{
   public void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
       req.setAttribute("name", "Rohit");
       req.setAttribute("age", 2);
       RequestDispatcher rd = req.getRequestDispatcher("implicitRequest.jsp");
       rd.forward(req, res);
   }
}

