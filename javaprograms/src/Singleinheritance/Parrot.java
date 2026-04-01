package Singleinheritance;
class  Bird
{
	void fly()
	{
		System.out.println("Bird is flying");
	}
}
class Parrot extends Bird
{ 
	void talk()
	{
		System.out.println("Parrot is talking");
    }
    public static void main(String[] args) 
	{
     Parrot p = new Parrot();
     p.fly();
     p.talk();
   }
}

