package NS_S_sameclass_MPRT;
class Parallelogram 
{
     int area(int b, int h)
	{
		 return b*h;
	}
	public static void main(String[] args) 
	{
		int x= new Parallelogram().area(18,7);
		System.out.println(x);
	}
}
