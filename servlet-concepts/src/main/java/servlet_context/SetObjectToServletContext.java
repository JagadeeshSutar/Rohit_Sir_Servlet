package servlet_context;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/sertObject")
public class SetObjectToServletContext extends HttpServlet{
	public void doGet(HttpServletRequest req,HttpServletResponse res) {
		Employee e = new Employee(12,"Jagadeesh");
		ServletContext sc = getServletContext();
		sc.setAttribute("myEmployee", e);
	}
}
