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
		System.out.println("salary is"+salary);
	}
	
	void printdetails()
	{
		System.out.println("name:"+name);
		System.out.println("age:"+age);
		 System.out.println("phonenum:"+phonenum);
                System.out.println("address:"+address);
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
		super.printsalary();
		System.out.println("specialization:"+specialization);
	}
}

class Manager extends Employee
{
	String dept;
	Manager(String name,int age,String phonenum,String address,long salary,String dept)
	{
		super(name,age,phonenum,address,salary);
		this.dept=dept;
	}
	void printdetails()
	{
		 super.printdetails();
                super.printsalary();
                System.out.println("dept:"+dept);
	}
}

public class Em
{
	public static void main(String[] args)
	{
		Employee e=new Employee("hari",18,"689","hghj",878);
		System.out.println("employee details");
		e.printsalary();
		e.printdetails();
		Officer o=new Officer("ggy",7,"78","fghgghj",78786,"gh");
		System.out.println("officer details");
		//o.printsalary();
		o.printdetails();
		Manager m=new Manager("ghg",55,"769","fhj",67680,"uh");
		System.out.println("manager details");
		//m.printsalary();
		m.printdetails();

	}
}
