package Pass_by_referance;
class Puma 
{
	void takeshoes()
	{
		System.out.println("BMW");
	}
}
class Users
{
	static void needshoes(Puma P2)
	{
	   P2.takeshoes();
	}
}
class Flipkart
{	
	public static void main(String[] args) 
	{
		Puma P= new Puma();
		Users.needshoes(P);
	}
}
