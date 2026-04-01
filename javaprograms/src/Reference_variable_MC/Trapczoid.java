package Reference_variable_MC;
class Trapczoid
{
	void area()
	{
		int w =6;
		int n=3;
		int h = 5;
		double result = 0.5*(w+n)*h;
		System.out.println(result);
	}
	public static void main(String[] args) 
	{
		Trapczoid t= new Trapczoid();
		t.area();
	}
}