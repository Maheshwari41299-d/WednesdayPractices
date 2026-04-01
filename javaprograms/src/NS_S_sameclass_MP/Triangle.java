package NS_S_sameclass_MP;
class Triangle 
{
	void area(int b, int h)
	{
		double r =0.5;
		double res = r*b*h;
		System.out.println(res);
	}
	public static void main(String[] args) 
	{
		new Triangle().area(10,20);
	}
}
