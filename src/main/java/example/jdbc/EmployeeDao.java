package example.jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

public class EmployeeDao implements DaoInterface<Employee, Integer> {
    @Override
    public Collection<Employee> retrieveAll() {
        String query="select * from emp_master";
        Collection <Employee> empcollection=new ArrayList<>();
        
        try(
                Connection db=Jdbc_utils.getConnaction();
                Statement stmt=db.createStatement();
                ResultSet rs=stmt.executeQuery(query);
                
                ){
            while(rs.next()) {
                Integer empno=rs.getInt(1);
                String name=rs.getString(2);
                String job=rs.getString(3);
                Float salary=rs.getFloat(4);
                Employee e=new Employee(empno,name,job,salary);
                empcollection.add(e);
            }
            
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        return empcollection;
    }

	@Override
	public Employee retriveOne(Integer employeeId) {
		// TODO Auto-generated method stub
		String sqlquery="select * from emp_master where empno = ?";
		//String sqlquery="select * from emp_master where sal between  ? and ?";
		Employee foundEmployee = null;
		try(
				Connection db=Jdbc_utils.getConnaction();
				PreparedStatement pstmt = db.prepareStatement(sqlquery);
				){
			
			pstmt.setInt(1, employeeId);
			ResultSet rs = pstmt.executeQuery();
		    if(rs.next()) {	
		    	//if found
		    	Integer empno=rs.getInt(1);
                String name=rs.getString(2);
                String job=rs.getString(3);
                Float salary=rs.getFloat(4);
                foundEmployee =new Employee(empno,name,job,salary);
               
		    }
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		return foundEmployee;
	}

	@Override
	public void create(Employee emp) {
		// TODO Auto-generated method stub
		String sqlQuery = "insert into emp_master values(?,?,?,?)";
		try(
				Connection db=Jdbc_utils.getConnaction();
				PreparedStatement pstmt = db.prepareStatement(sqlQuery);
				){
			Integer empNo = emp.getEmpno();
			String name = emp.getName();
			String desgn = emp.getJob();
			double salary = emp.getSal();
			
			pstmt.setInt(1, empNo);
			pstmt.setString(2, name);
			pstmt.setString(3, desgn);
			pstmt.setDouble(4, salary);
			int count = pstmt.executeUpdate();
            System.out.println(count+" record inserted");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	}

	@Override
	public void update(Employee emp) {
		// TODO Auto-generated method stub
		String sqlQuery = "update emp_master set ename = ?,job=?,sal=? where empno=?";
		try(
				Connection db=Jdbc_utils.getConnaction();
				PreparedStatement pstmt = db.prepareStatement(sqlQuery);
				
				){
			Integer empNo = emp.getEmpno();
			String name = emp.getName();
			String desgn = emp.getJob();
			double salary = emp.getSal();
			
			pstmt.setInt(4, empNo);
			pstmt.setString(1, name);
			pstmt.setString(2, desgn);
			pstmt.setDouble(3, salary);
			int count = pstmt.executeUpdate();
            System.out.println(count+" record updated");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	}

	@Override
	public void delete(Integer id) {
		// TODO Auto-generated method stub
		 String sqlQuery = "delete from emp_master where empno=?";
		 try(
					Connection db=Jdbc_utils.getConnaction();
					PreparedStatement pstmt = db.prepareStatement(sqlQuery);
					
					){
 
			  pstmt.setInt(1, id);
			 int count = pstmt.executeUpdate();
			 System.out.println(count+"record updated");
		 }
		 catch(Exception e) {
			 e.printStackTrace();
		 }
	}

		
	}

