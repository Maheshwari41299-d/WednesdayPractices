package NS_S_sameclass_MRT;
class Square 
{
	int area()
	{
		int a =6;
		return a*a;
	}
	public static void main(String[] args) 
	{
		int x =new Square().area();
		System.out.println(x);
	}
}