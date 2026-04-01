package Constructor;
class Home 
{
	String homeColor;
	int homeCost;
	Home(String h, int a)
	{
		homeColor=h;
		homeCost= a;
	}
	public static void main(String[] args) 
	{  
		Home h1= new Home("Blue", 800000);
		Home h2= new Home("Royal Blue", 1200000);
		System.out.println(h1.homeColor+" "+h1.homeCost);
		System.out.println(h2.homeColor+" "+h2.homeCost);
	}
}
