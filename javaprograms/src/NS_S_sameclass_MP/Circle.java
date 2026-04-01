package NS_S_sameclass_MP;
class Circle
{
	void area(int r)
	{
		double pi=3.142;
        System.out.println(pi*r*r);
	}
	public static void main(String[] args) 
	{
		new Circle().area(5);
	}
}