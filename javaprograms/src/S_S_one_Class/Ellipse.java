package S_S_one_Class;
class Ellipse 
{
	void area()
	{
		int a= 10;
		int b= 30;
		double pi=3.142;
		double area=pi*a*b;
		System.out.println(area);
	}
	public static void main(String[] args) 
	{
	   new Ellipse().area();	
	}
}
