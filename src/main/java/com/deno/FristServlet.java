package com.deno;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class FristServlet
 */
@WebServlet("/FristServlet")
public class FristServlet extends HttpServlet {
	int count =0;
	private static final long serialVersionUID = 1L;
       
    @Override
    	public void init(ServletConfig config) throws ServletException {
    		
    		super.init(config);
    		System.out.println("Servlet Initiatlized value of count is "+count);
    	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 count++;
		 System.out.println("requested number "+count+ " is recieved");
		PrintWriter  out = response.getWriter();
		  response.setContentType("text/html");
		  out.println("<html><head>");
		  out.println("<title>First Servlet</title>");
		  out.println("</head>");
		  out.println("<body>");
		  out.println("<h1> Welcome to the world of servlets</h1>");
		  out.println("</body></head>");
		//response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}
	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		super.destroy();
		System.out.println("servlet removed from service");
	}

}
