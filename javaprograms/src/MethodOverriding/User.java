package MethodOverriding;
class Bookmyshow 
{
	void book()
	{
		System.out.println("Book generat ticket");
	}
}
class Moviebooking extends Bookmyshow
{
	void book()
	{
		System.out.println("Book movie ticket");
	}
}
class Concertbooking extends Bookmyshow
{
	void book()
	{
		System.out.println("Book concert ticket");
	}
}
class User
{
public static void main(String[] args) 
	{
		Moviebooking m= new Moviebooking();
		Concertbooking c=new Concertbooking();
		m.book();
		c.book();
	}
}
