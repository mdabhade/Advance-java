package example.jdbc;
public class Employee {
    private int empno;
    private String name;
    private String job;
    private double sal;
    

    public Employee() {
        
    }


    public Employee(int empno, String name, String job, double sal) {
        super();
        this.empno = empno;
        this.name = name;
        this.job = job;
        this.sal = sal;
    }


    public int getEmpno() {
        return empno;
    }


    public void setEmpno(int empno) {
        this.empno = empno;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getJob() {
        return job;
    }


    public void setJob(String job) {
        this.job = job;
    }


    public double getSal() {
        return sal;
    }


    public void setSal(double sal) {
        this.sal = sal;
    }


	@Override
	public String toString() {
		return "Employee [empno=" + empno + ", name=" + name + ", job=" + job + ", sal=" + sal + "]";
	}
    

}