package request_dispatcher_using_forward_method;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/calculator")
public class CalculateBMI extends HttpServlet{
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		double weight = Double.parseDouble(req.getParameter("weight"));
		double height = Double.parseDouble(req.getParameter("height"));
		
		
		
		double BMI = weight/(height*height);
		
		
		RequestDispatcher rd = req.getRequestDispatcher("/bmiResult");
		
		req.setAttribute("height", height);
		req.setAttribute("weight", weight);
		req.setAttribute("value", BMI);
		
		rd.forward(req, res);
	}
}
