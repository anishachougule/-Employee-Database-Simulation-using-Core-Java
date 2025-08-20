package database;

public class Employee {
	String name;
	int empid;
	int deptno;
	int managerno;
	String hireDate;
	double sal;
	double comm;
	String job;
	

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Employee(String name, int empid, int deptno, int managerno,String job, String hireDate,
			double sal, double comm) {
		super();
		this.name = name;
		this.empid = empid;
		this.deptno = deptno;
		this.managerno = managerno;
		this.hireDate = hireDate;
		this.sal = sal;
		this.comm = comm;
		this.job = job;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "[name :"+ name+ " empid: " + empid + " Deptno : " +deptno+ " Job:"
				+job+ " HireDate : " +hireDate+ " ManagerId : " +managerno+ " Salary:"
				+sal+ " Commision: " + comm+ "]";
	}
	

	
	
	
}
