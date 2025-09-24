package request_dispatcher_using_forward_method;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/bmiResult")
public class BMIResult extends HttpServlet{
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException {
		
		double height = (Double)req.getAttribute("height");
		double weight = (Double)req.getAttribute("weight");
		double BMI = (Double)req.getAttribute("value");
		String result="";
		System.out.println(height);
		System.out.println(weight);
		System.out.println(BMI);
		
		if(BMI<18) {
			result = "User wieght";
		}else if(BMI >=10 && BMI <= 25) {
			result = "Normal";
			
		}else if(BMI >25 && BMI<=30) {
			result = "Over weight";
		}else {
			result = "Obese";
		}
		
		PrintWriter pw = res.getWriter();
		pw.write("<h1>BMI RESULT</h1>");
		pw.write("<h1>height :"+height+"</h1>");
		pw.write("<h1>weight :"+weight+"</h1>");
		pw.write("<h1>BMI :"+BMI+"</h1>");
		pw.write("<h1> "+result+"</h1>");
	}
}
