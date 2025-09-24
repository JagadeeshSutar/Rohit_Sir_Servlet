package servlet_context;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/servletContext")
public class Demo extends HttpServlet{
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
		ServletContext sc = getServletContext();
		String url = sc.getInitParameter("url");
		String user = sc.getInitParameter("username");
		
		Employee e = (Employee)sc.getAttribute("myEmployee");
		
		PrintWriter pw = res.getWriter();
		pw.write("<h1>"+url+"</h1>");
		pw.write("<h1>"+user+"</h1>");
		pw.write("<h1>"+e+"</h1>");
		
	}
}
