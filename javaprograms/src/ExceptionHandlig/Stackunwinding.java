package ExceptionHandlig;

public class Stackunwinding {

	public static void main(String[] args) 
	{
		disp3();
	}
	static void disp3()
	{
		disp2();
		System.out.println("disp3");
	}
    static void disp2()
    {
    	disp1();
    	System.out.println("disp2");
    }
    static void disp1()
    {
    	int a=10/0;
    	System.out.println(a);
    }
}
