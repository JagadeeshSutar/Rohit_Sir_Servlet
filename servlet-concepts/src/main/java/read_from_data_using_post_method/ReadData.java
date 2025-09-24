package read_from_data_using_post_method;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/readData")
public class ReadData extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String age = req.getParameter("age");
		System.out.println(resp);
		System.out.println(req);

		PrintWriter pw = resp.getWriter();
		pw.write("<h1>" + name + "</h1>");
		pw.write("<h1>" + age + "</h1>");
	}
}
