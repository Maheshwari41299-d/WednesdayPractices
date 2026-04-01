package NS_S_sameclass_MP;
class Square 
{
	void area(int a)
	{
	  int x=a*a;
	  System.out.println(x);
	}
	public static void main(String[] args) 
	{
		new Square().area(6);
	}
}
