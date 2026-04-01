package Thiskeyword;
class Car 
{
	String carName;
	String carColor;
	int carCost;
	
	Car(String carName, String carColor, int carCost)
	{
		this.carName=carName;
		this.carColor=carColor;
		this.carCost= carCost;
	}
	public static void main(String[] args) 
	{
		Car C1 = new Car("white","Suziki",95000);
		Car C2 = new Car("Red","Hyndai",90000);
		System.out.println(C1.carName+" "+C1.carColor+" "+C1.carCost);
		System.out.println(C2.carName+" "+C2.carColor+" "+C2.carCost);
	}
}
