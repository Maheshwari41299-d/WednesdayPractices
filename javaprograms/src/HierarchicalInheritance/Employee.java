package HierarchicalInheritance;
class Person 
{
	void speak()
	{ 
		System.out.println("Person is Speaking");
	}
}
class Student extends Person
{
	void study()
	{
		System.out.println("Student is studyng");
	}
}
class Employee extends Person
{
	void work()
	{
		System.out.println("Employee is working");
	}
public static void main(String[] args) 
	{
		Employee e= new Employee();
		e.speak();
		e.work();
		Student s= new Student();
		s.speak();
		s.study();
		
	}
}
