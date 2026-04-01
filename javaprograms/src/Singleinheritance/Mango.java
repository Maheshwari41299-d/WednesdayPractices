package Singleinheritance;
class Fruit 
{
	void taste()
	{
		System.out.println("Fruit is tasty");
	}
}
class Mango extends Fruit
{
	void color()
	{
		System.out.println("Mango is yellow");
	}
     public static void main(String[] args) 
	{
		Mango m= new Mango();
		m.taste();
		m.color();
	}
}
