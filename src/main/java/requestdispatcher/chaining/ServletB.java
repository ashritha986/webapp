package requestdispatcher.chaining;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

@WebServlet("/ServletB")
public class ServletB extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public ServletB() {
        super();
      
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		LocalDate today = (LocalDate) request.getAttribute("today");
		String msg =request.getAttribute("msg").toString();
		PrintWriter out = response.getWriter();
		
		response.setContentType("text/html");
			out.println("<html><head>");
			  out.println("<title>Inbox</title>");
			  out.println("</head>");
			  out.println("<body>");
			  out.println("<h1 style = 'color : red;'>Invalid userid/password</h1>");
			  out.println("<h2> Today: </h2>");
			  out.println("</body></head>");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		doGet(request, response);
	}

}
