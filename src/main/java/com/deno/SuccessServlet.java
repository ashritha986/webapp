package com.deno;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/SuccessServlet")
public class SuccessServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public SuccessServlet() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("user");
		PrintWriter out = response.getWriter();
		 response.setContentType("text/html");
			out.println("<html><head>");
			  out.println("<title>Success</title>");
			  out.println("</head>");
			  out.println("<body>");
			  out.println("<h1> Welcome " + username +"</h1>");
			  out.println("<h2> Home Page</h2>");
			  out.println("</body></head>");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
