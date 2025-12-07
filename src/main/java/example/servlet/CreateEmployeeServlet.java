package example.servlet;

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


@WebServlet(name = "myCreateEmployeeServlet", urlPatterns = { "/createEmp" })
public class CreateEmployeeServlet extends HttpServlet {



    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
        System.out.println("Request recieved");
        String contentType = "text/html"; //MIME type
        response.setContentType(contentType);
        PrintWriter out = response.getWriter();
        
         String empno = request.getParameter("empno");
         String name = request.getParameter("name");    
         String desg = request.getParameter("job");
         String salary = request.getParameter("sal");

         Integer empId = Integer.parseInt(empno);
         float sal = Float.parseFloat(salary);
          Employee emp=new Employee(empId,name,desg,sal);
          DaoInterface<Employee, Integer> daoref=new EmployeeDao();
          daoref.create(emp);
          out.println("employee is added");
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
      doGet(request, response);
      
    }
    
}