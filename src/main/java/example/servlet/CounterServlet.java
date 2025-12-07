package example.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import example.jdbc.DaoInterface;
import example.jdbc.Employee;
import example.jdbc.EmployeeDao;


@WebServlet(name = "myCounterServlet", urlPatterns = { "/doCount" })
public class CounterServlet extends HttpServlet{


    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
        System.out.println("Request recieved");
        String contentType = "text/html"; //MIME type
        response.setContentType(contentType);
        PrintWriter out = response.getWriter();
        int count=0;
        HttpSession session=request.getSession();
        if(session.isNew()) {
        	count=1;
        	String sessionId=session.getId();
        	System.out.println("session created with id "+sessionId);
        }
        else {
        	int cnt=(Integer)session.getAttribute("currentCount");
        	count=cnt+1;
        }
        session.setAttribute("currentCount", count);
    	RequestDispatcher dispatcher=request.getRequestDispatcher("counter.html");
    	out.println("<h1>Hit count:</h1>"+count);
    	dispatcher.include(request, response);
       
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
      doGet(request, response);
      
    }

}
