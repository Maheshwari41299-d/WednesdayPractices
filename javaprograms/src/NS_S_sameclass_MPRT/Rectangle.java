package NS_S_sameclass_MPRT;
class Rectangle 
{
	int area(int w, int h)
	{
		return w*h;
	}
	public static void main(String[] args) 
	{
	   int x= new Rectangle().area(10,6);
	   System.out.println(x);
	}
}
