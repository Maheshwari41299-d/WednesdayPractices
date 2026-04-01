package S_S_one_Class;
class Triangle 
{
	void area()
	{
		int a=10;
		int b=6;
		double area=0.5*a*b;
		System.out.println(area);
	}
	public static void main(String[] args) 
	{
		new Triangle().area();
		
	}
}
