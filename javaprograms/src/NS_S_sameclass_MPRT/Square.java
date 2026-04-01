package NS_S_sameclass_MPRT;
class Square 
{
	int area(int a)
	{
		return a*a;
	}
	public static void main(String[] args) 
	{
		int x =new Square().area(6);
		System.out.println(x);
	}
}