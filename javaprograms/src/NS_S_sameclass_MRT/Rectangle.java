package NS_S_sameclass_MRT;
class Rectangle 
{
	int area()
	{
		int w = 10;
		int h = 6;
		return w*h;
	}
	public static void main(String[] args) 
	{
	   int x =new Rectangle().area();
	   System.out.println(x);
	}
}
