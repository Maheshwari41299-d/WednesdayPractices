package Hybridinheritance;
class Vehicle 
{
	void fuletype()
	{
		System.out.println("Vehicle user fuel");
	}
}
class Car extends Vehicle
{
	void fourwheel()
	{
		System.out.println("Car has 4 wheels");
	}
}
class Bike extends Vehicle
{
	void twowheels()
	{
	System.out.println("Bike has 2 wheels");
	}
}
class Electrical extends Car
{
	void change()
	{
		System.out.println("Electrical car runs on battery");
	}
public static void main(String[] args) 
	{
	  Electrical e= new Electrical();
	  e.fuletype();
	  e.fourwheel();
	  e.change();
	}
}
