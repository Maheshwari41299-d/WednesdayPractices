package Reference_variable;
class Triangle 
{
	void area(int b, int h)
	{
		double r =0.5;
		double res = r*b*h;
		System.out.println(res);
	}
	public static void main(String[] args) 
	{
	 Triangle t= new Triangle();
	 t.area(10,20);
	}
}
