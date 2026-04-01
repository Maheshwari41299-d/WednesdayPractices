package Thiskeyword;
class Laptop
{
	String laptopName;
	int laptopCost;
	Laptop(String laptopName, int laptopCost)
		{
		this.laptopName=laptopName;
		this.laptopCost=laptopCost;
		
		}
	public static void main(String[] args) 
	{
		Laptop L1 = new Laptop("Dell",95000);
		Laptop L2 = new Laptop("Lenova",90000);
		System.out.println(L1.laptopName+" "+L1.laptopCost);
		System.out.println(L2.laptopName+" "+L2.laptopCost);	
	}
}
 