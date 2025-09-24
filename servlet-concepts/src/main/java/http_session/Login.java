package http_session;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class Login extends HttpServlet{
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		PrintWriter pw = res.getWriter();
		
		
		if(password.equals(1234)) {
			
			
		}else {
			RequestDispatcher rd = req.getRequestDispatcher("user_login_session.html");
			pw.write("<h1>Invalid credentials </h1>");
			rd.include(req, res);
		}
	}
}
