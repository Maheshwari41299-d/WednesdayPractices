package Pass_by_referance;
class Addition
{
	void disp(int a,int b)
	{
		System.out.println(a+b);
	}
}
class Results
{
	public static void main(String[] args) 
	{ 
		Addition A= new Addition();
		int a=10;
		int b=20;
		A.disp(a,b);
	}
}
