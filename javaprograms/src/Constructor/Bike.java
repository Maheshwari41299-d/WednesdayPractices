package Constructor;
class Bike 
{
	String bikeColor;
	int bikeCost;
	Bike(String h, int a)
		{
		bikeColor=h;
		bikeCost= 90000;
		}
	public static void main(String[] args) 
	{
		Bike B1 = new Bike("white",95000);
		Bike B2 = new Bike("red",90000);
		System.out.println(B1.bikeColor+" "+B1.bikeCost);
		System.out.println(B2.bikeColor+" "+B2.bikeCost);
	}
}
