package p1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


//@WebServlet("/Demo2")
public class Demo2 extends HttpServlet {
	
  
    public Demo2() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out =response.getWriter();
		String name=request.getParameter("uname");
		int id=Integer.parseInt(request.getParameter("id"));
		double marks=Double.parseDouble(request.getParameter("marks"));
		String lastName=request.getParameter("lastname");
		
		out.print("<html>");
		out.print("<head>");
		out.print("</head>");
		out.print("<body>");
		
		out.print("<h1>");

		out.print(name +"<br>");
		out.print(id +"<br>");
		out.print(marks +"<br>");
		out.print(lastName +"<br>");

		
		out.print("</h1>");

		
		out.print("</body>");
		out.print("</html>");






		
	}

}
