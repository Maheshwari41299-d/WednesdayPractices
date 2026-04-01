package NS_S_sameclass_MP;
class Ellipse 
{
	void area(int a, int b)
	{
		double pi = 3.14;
		System.out.println(pi*a*b);
	}
	public static void main(String[] args) 
	{
		new Ellipse().area(6,4);
	}
}
