package Abstractprograms;

abstract class Home 
{
	abstract void apple();
	abstract void mango();
}
class Guest1 extends Home
{
	void apple()
	{
		System.out.println("Apple Juice");
	}
	void mango()
	{
		System.out.println("Mango Juice");
	}
}
class Guest2 extends Home
{
	void apple()
	{
		System.out.println("Apple Cake");
	}
	void mango()
	{
		System.out.println("Mango Pickle");
	}
}
class Mainclass
{
	public static void main(String[] args) 
	{
      Guest1 g= new Guest1();
           g.apple();
           g.mango();
           
      Guest2 g2= new Guest2();
    		 g2.apple();
             g2.mango();
	}

}
