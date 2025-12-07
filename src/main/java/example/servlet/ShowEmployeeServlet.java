package example.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import example.jdbc.DaoInterface;
import example.jdbc.Employee;
import example.jdbc.EmployeeDao;


@WebServlet(name = "myShowEmployeeServlet", urlPatterns = { "/showEmp" })
public class ShowEmployeeServlet extends HttpServlet{


    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
        System.out.println("Request recieved");
        String contentType = "text/html"; //MIME type
        response.setContentType(contentType);
        PrintWriter out = response.getWriter();
        Object obj=
        request.getAttribute("currentEmp");
        Employee emp=(Employee)obj;
        
        out.println("<h1>employee details</h1>");
        String name=emp.getName();
        String job=emp.getJob();
        double sal=emp.getSal();
        out.println("name:"+name);
        out.println("job:"+job);
        out.println("salary:"+sal);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
      doGet(request, response);
      
    }

}
