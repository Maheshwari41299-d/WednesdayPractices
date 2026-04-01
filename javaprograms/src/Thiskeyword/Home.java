package Thiskeyword;
class Home 
{
	String hName;
	String hColor;
	int hCost;
	Home(String hName, String hColor, int hCost)
	{
		this.hName=hName;
		this.hColor=hColor;
		this.hCost=hCost;
	}
	public static void main(String[] args) 
	{
		Home h1= new Home("Sky Park","Red",6000000);
		Home h2= new Home("GazaGrand","Peach",6500000);
		System.out.println(h1.hName+" "+h1.hColor+" "+h1.hCost);
		System.out.println(h2.hName+" "+h2.hColor+" "+h2.hCost);
	}
}
