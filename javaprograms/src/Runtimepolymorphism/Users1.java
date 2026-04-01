package Runtimepolymorphism;
class Search 
{
	void Vehicle()
	{
		System.out.println("Auto is booked");
	}
}
class Auto extends Search
{
	void Vehicle()
	{
		System.out.println("Auto pet is booked");
	}
}
class Car extends Search
{
	void Vehicle()
	{
	   System.out.println("Car is booked");
	}
}
class Metroticket extends Search
{
	void Vehicle()
	{
		System.out.println("Ticket is booked");
	}
}
class Ola
{
	static void book(Search s)
	{
		s.Vehicle();
	}
}
class Users1
{		
	public static void main(String[] args) 
	{
		Metroticket m= new Metroticket();
		Ola.book(m);
		Car c = new Car();
		Ola.book(c);	
	}
}
