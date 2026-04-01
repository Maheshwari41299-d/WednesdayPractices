package NS_S_sameclass_MRT;
class Parallelogram 
{
	int area()
	{
		int b = 18;
		int h = 7;
		return b*h;
	}
	public static void main(String[] args) 
	{
		int x =new Parallelogram().area();
		System.out.println(x);
	}
}
