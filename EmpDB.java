package database;


public class EmpDb {
	private String user;
	
	private String pass;
	
	private boolean connect;
	
	private Employee [] db = new Employee[10];
	
	private int count =0;
	
	private int index =0;
	
	public EmpDb() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public EmpDb(String user , String pass )
	{
		super();
		this.user = user;
		this.pass = pass;
		
		System.out.println("DB Created");
	}
	
	public void login (String user , String pass)
	{
		if (this.user.equals(user) &&  this.pass.equals(pass)) {
			connect = true;
			System.out.println("Database Conected");
		}
		else {
			System.out.println("Could not resolve the Connect identifier");
		}
	}
	public boolean addEmployee(String name, int empid, int deptno, 
			int managerno,String job, String hireDate,
			double sal, double comm)
		{
		if (connect && count<0.7*db.length) {
			db[index] = new Employee(name , empid, deptno , managerno
					,job,hireDate,sal,comm);
			
		count++;
		index++;
		
		return true;
		}
		else if (connect) {
			Employee[] temp = new Employee[db.length*2];
			
			for (int i = 0; i < db.length; i++) {
				temp[i] = db[i];
			}
			db = temp;
			
			db[index] = new Employee(name , empid, deptno , managerno
					,job,hireDate,sal,comm);
			
			count++;
			index++;
			return true;
		}
		else {
			System.out.println("Could not resolve the Connect identifier");
			return false;
		}
		
	}
	public void showDB()
	{
		if (connect) {
			for (int i = 0; i < count; i++) {
				System.out.println(db[i]);
			}
		}
		else {
			System.out.println("Could not resolve the Connect identifier");
		}
	}
	public void searchByJob(String job)
	{
		Boolean check = false;
		if (connect) {
			for (int i = 0; i < count; i++) {
				if (db[i].job.equalsIgnoreCase(job)) {
					check = true;
					System.out.println(db[i]);
				}
			}
			if (!check) {
				System.out.println("No Rows selected");
			}
		}
	}
	public void searchByDeptno(int deptno)
	{
		boolean check = false;
		if (connect) {
			for (int i = 0; i < count; i++) {
				if (db[i].deptno ==deptno) {
					check = true;
					System.out.println(db[i]);
				}
			}
			if (!check) {
				System.out.println("No rows Selected");
			}
		}
		else {
			System.out.println("Could not resolve the Connect identifier");
		}
	}
	public void searchBySalary(double sal , char ch) 
	{
		Boolean check = false;
		if (connect) {
		    switch (ch) {
			case '<': 
					for (int i = 0; i < count; i++) {
						if (db[i].sal<sal) {
							check = true;
							System.out.println(db[i]);
						}
					}
					if (!check) {
						System.out.println("No Rows Selected");
					}
					break;
			case '>': 
				for (int i = 0; i < count; i++) {
					if (db[i].sal>sal) {
						check = true;
						System.out.println(db[i]);
						}
					}
					if (!check) {
						System.out.println("No Rows Selected");
					}
					break;
					
			case '=': 
				for (int i = 0; i < count; i++) {
					if (db[i].sal==sal) {
						check = true;
						System.out.println(db[i]);
						}
					}
					if (!check) {
						System.out.println("No Rows Selected");
					}
					break;
					
			default:
				System.out.println("Invalid Relational Operator");
				break;
				}
			}
			else {
				System.out.println("Could not resolve the Connect identifier");
			}
		}
	public void searchByCommission(double comm , char ch) 
	{
		Boolean check = false;
		if (connect) {
		    switch (ch) {
			case '<': 
					for (int i = 0; i < count; i++) {
						if (db[i].comm<comm) {
							check = true;
							System.out.println(db[i]);
						}
					}
					if (!check) {
						System.out.println("No Rows Selected");
					}
					break;
			case '>': 
				for (int i = 0; i < count; i++) {
					if (db[i].comm>comm) {
						check = true;
						System.out.println(db[i]);
						}
					}
					if (!check) {
						System.out.println("No Rows Selected");
					}
					break;
					
			case '=': 
				for (int i = 0; i < count; i++) {
					if (db[i].comm==comm) {
						check = true;
						System.out.println(db[i]);
						}
					}
					if (!check) {
						System.out.println("No Rows Selected");
					}
					break;
					
			default:
				System.out.println("Invalid Relational Operator");
				break;
				}
			}
			else {
				System.out.println("Could not resolve the Connect identifier");
			}
		}
	public void workingUnderManager(String name)
	{
		boolean check = false;
		if (connect) {
			int id= searchName(name);
			if (id>=0) {
				for (int i = 0; i < count; i++) {
					if (db[i].managerno==id) {
						check=true;
						System.out.println(db[i]);
					}
				}
				if (!check) {
					System.out.println("No rows Selected");
				}
			}
			else {
				System.out.println("Employee Not found");
			}
		}
		else {
			System.out.println("Could not resolve the Connect identifier");
		}
	}
	public int searchName(String name)
	{
		boolean check = false;
		if (connect) {
			for (int i = 0; i < count; i++) {
				check = true;
				System.out.println(db[i].empid);;
			}
			if (!check) {
				return -1;
			}
		}
		else {
			System.out.println("Could not resolve the Connect identifier");
		}
		return -1;
	}
	public int searchByName(String name)
	{
		boolean check = false;
		if (connect) {
			for (int i = 0; i < count; i++) {
				if (db[i].name.equalsIgnoreCase(name)) {
					check = true;
					
					System.out.println(db[i]);
					return db[i].empid;
				}
			}
			if (!check) {
				System.out.println("No Rows Selected");
				return -1;
			}
		}
		else {
			System.out.println("Could not resolve the Connect identifier");
		}
		return -1;
	}
	
	public void maxSalary()
	{
		if (connect) {
			double max = 0;
			int maxIndex = 0;

		    for (int i = 0; i < count; i++) {
		        if (db[i].sal > max) {
		            maxIndex = i;
		            max = db[i].sal;
		        }
		    }
		    System.out.println(db[maxIndex]);
		}
		else {
			System.out.println("Could not resolve the Connect identifier");
		}
	}
	public void secMaxSalary()
	{
		 if (connect) {
			 double max = 0;
			 double secondMax = 0;
			 int indexOfMax = 0 ; 
			 int indexOfSecMax =0;

			    for (int i = 0; i < count; i++) {
			        if (db[i].sal>max) {
						secondMax = max;
						indexOfSecMax = indexOfMax;
						max = db[i].sal;
						indexOfMax = i;
					}
			        else if (db[i].sal>secondMax) {
						indexOfSecMax =i;
						secondMax = db[i].sal;
					}
			    }
			    System.out.println("Second max Salary is "+db[indexOfSecMax]);
		}
		 else {
			 System.out.println("Could not resolve the Connect identifier");
		}
	}
	public void sortBy(String attri)
	{
		if (attri == "EmpId" || attri =="Salary" || attri =="managerNo" || attri=="DeptNo" ||
				attri =="Name" || attri == "JobRole") {
			for (int i = 0; i < count-1; i++) {
				for (int j = 0; j < count -1-i; j++) {
					if (checkSwap(db[j],db[j+1],attri)>0) {
						Employee temp = db[i];
						db[j] =db[j+1];
						db[j+1] = temp;
					}
				}				
			}
		}
		else {
			System.out.println("Attribute is not found");
		}
	}
	private int checkSwap(Employee e1 , Employee e2 , String attri)
	{
		switch(attri)
		{
			case "Empid" :
			{
				return checkSwap0(e1.empid, e2.empid);
			}
			case "Salary" :
			{
				return checkSwap0(e1.sal , e2.sal);
			}
			case "managerNo" :
			{
				return checkSwap0(e1.managerno,e2.managerno);
			}
			case "DeptNo" :
			{
				return checkSwap0(e1.deptno, e2.deptno);
			}
			case "Name" :
			{
				return e1.name.compareTo(e2.name);
			}
			case "JobRole" : 
			{
				return e1.job.compareTo(e2.job);
			}
			default:
			{
				return -100;
			}
		}
	}
	private int checkSwap0(double n1 , double n2)
	{
		if (n1>n2) {
			return 1;
		}
		else if (n1<n2) {
			return -1;
		}
		return 0;
	}
	
	
	
	
	
	
	
	
	

}
