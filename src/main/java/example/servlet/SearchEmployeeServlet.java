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


@WebServlet(name = "mySearchEmployeeServlet", urlPatterns = { "/searchEmp" })
public class SearchEmployeeServlet extends HttpServlet {



    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
        System.out.println("Request recieved");
        String contentType = "text/html"; //MIME type
        response.setContentType(contentType);
        PrintWriter out = response.getWriter();
        
         String empno = request.getParameter("empno");
         Integer empId=Integer.parseInt(empno);
        
        DaoInterface<Employee, Integer> daoref=new EmployeeDao();
         Employee foundemp= daoref.retriveOne(empId);
         RequestDispatcher dispatcher=null;
         if(foundemp==null) {
        	 dispatcher=request.getRequestDispatcher("searchEmployee.html");
        	out.println("<h2> employee with give id does not exist please try again</h2>");
        	dispatcher.include(request, response);
         }
         else {
        	 
        	
        	 dispatcher=request.getRequestDispatcher("showEmp");
        	 request.setAttribute("currentEmp",foundemp);
        	 dispatcher.forward(request, response);
       	 
         }
          
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
   
      doGet(request, response);
      
    }
    
}