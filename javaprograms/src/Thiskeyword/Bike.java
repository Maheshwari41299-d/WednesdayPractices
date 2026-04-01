package Thiskeyword;
class Bike 
{
	String bikeName;
	String bikeColor;
	int bikeCost;
	
	Bike(String bikeName, String bikeColor, int bikeCost)
		{
		this.bikeName=bikeName;
		this.bikeColor=bikeColor;
		this.bikeCost= bikeCost;
		}
	public static void main(String[] args) 
	{
		Bike B1 = new Bike("white","Dukkati",95000);
		Bike B2 = new Bike("Red","Honda",90000);
		System.out.println(B1.bikeName+" "+B1.bikeColor+" "+B1.bikeCost);
		System.out.println(B1.bikeName+" "+B2.bikeColor+" "+B2.bikeCost);
	}
}
