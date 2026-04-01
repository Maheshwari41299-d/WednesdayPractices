package Thiskeyword;
class Employee 
{
	String empName;
	int empID;
	int empSal;
	Employee(String empName,int empID, int empSal)
	{
		this.empName=empName;
		this.empID=empID;
		this.empSal=empSal;
	}
	public static void main(String[] args) 
	{
		Employee e1= new Employee("Ravi",2029, 45000);
		Employee e2= new Employee("Rani",30033, 50000);
		
		System.out.println(e1.empName+" "+e1.empID+" "+e1.empSal);
		System.out.println(e2.empName+" "+e2.empID+" "+e2.empSal);
		
	}
}
