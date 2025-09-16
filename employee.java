class Employee
{
	String name;
	int age;
	String phonenum;
	String address;
	long salary;
	Employee(String name,int age,String phonenum,String address,long salary)
	{
		this.name=name;
		this.age=age;
		this.phonenum=phonenum;
		this.address=address;
		this.salary=salary;
	}
	void printsalary()
	{
		System.out.println("Salary of employee is "+salary);
	}
	void printdetails()
	{
		System.out.println("name is "+name);
		System.out.println("age is "+age);
		System.out.println("phonenum is "+phonenum);
		 System.out.println("address is "+address);
		 System.out.println("salary is "+salary);
	}
}

class Officer extends Employee
{
	String specialization;
	Officer(String name,int age,String phonenum,String address,long salary,String specialization)
	{
		super(name,age,phonenum,address,salary);
		this.specialization=specialization;
	}
	void printdetails()
	{
		super.printdetails();
		System.out.println("specialization is "+specialization);
		super.printsalary();
	}
}

class Manager extends Employee
{
	String department;
	Manager(String name,int age,String phonenum,String address,long salary,String department)
	{
		super(name,age,phonenum,address,salary);
		this.department=department;
	}
	void printdetails()
	{
		super.printdetails();
		System.out.println("department is "+department);
		super.printsalary();
	}
}

public class employee
{
	public static void main(String[] args)
	{
		Employee e=new Employee("john",23,"456-876","pambady",56786);
		System.out.println("employee details");
		e.printdetails();
		e.printsalary();
		Officer o=new Officer("hari",24,"787-347","adoor",65538,"data scientist");
		System.out.println("officer details");
		o.printdetails();
		//o.printsalary();
		Manager m=new Manager("amal",23,"567-234","kannur",150000,"IT");
		System.out.println("manager details");
		m.printdetails();
		//m.printsalary();
	}
}
