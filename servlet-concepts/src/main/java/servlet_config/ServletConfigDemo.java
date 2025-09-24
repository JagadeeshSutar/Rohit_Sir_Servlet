package servlet_config;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ServletConfigDemo extends HttpServlet{
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
		ServletConfig sc = getServletConfig();
		
		String name = sc.getInitParameter("name");
		String age = sc.getInitParameter("age");
		
		PrintWriter pw = res.getWriter();
		pw.write("<h1>"+name+"</h1>");
		pw.write("<h1>"+age+"</h1>");
	}
}
