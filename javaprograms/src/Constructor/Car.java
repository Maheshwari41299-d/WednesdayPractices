package Constructor;
class Car 
{
	String carColor;
	String carName;
	int carCost;
	Car(String h, String n, int a)
		{
		carColor=h;
		carCost= a;
		carName= n;
		}
	public static void main(String[] args) 
	{
		Car C1 = new Car("white","Benz",9500000);
		Car C2 = new Car("red","Benz",9000000);
		System.out.println(C1.carColor+" "+C1.carCost+" "+C1.carName);
		System.out.println(C2.carColor+" "+C2.carCost+" "+C2.carName);
	}
}
