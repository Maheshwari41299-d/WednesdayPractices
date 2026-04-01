package HierarchicalInheritance;
class Bird 
{
	void fly()
	{
		System.out.println("Bird is flying");
	}
}
class Sparrow extends Bird
{
	void chirp()
	{
		System.out.println("Sparrow is chirping");
	}
}
class Crow extends Bird
{
	void caw()
	{
		System.out.println("crow is cawing");
	}
public static void main(String[] args) 
	{
		Sparrow s= new Sparrow();
		s.fly();
		s.chirp();
		Crow c= new Crow();
		c.fly();
		c.caw();
	}
}
