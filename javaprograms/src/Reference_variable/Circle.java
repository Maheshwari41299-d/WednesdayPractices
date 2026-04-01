package Reference_variable;
class Circle
{
	void area(int r)
	{
		double pi=3.142;
        System.out.println(pi*r*r);
	}
	public static void main(String[] args) 
	{
		Circle c = new Circle();
			c.area(5);
	}
}