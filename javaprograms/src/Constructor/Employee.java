package Constructor;
class Employee 
{
	int empId;
	int empSal;
	Employee(int a, int b)
	{
		empId=a;
		empSal=b;
	}
	public static void main(String[] args) 
	{
		Employee e1= new Employee(2029, 45000);
		Employee e2= new Employee(30033, 50000);
		
		System.out.println(e1.empId+" "+e1.empSal);
		System.out.println(e2.empId+" "+e2.empSal);
		
	}
}
