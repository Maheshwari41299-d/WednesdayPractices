package ExceptionHandlig;

public class Sample {

	public static void main(String[] args) {
		System.out.println("Main Start");
		try {
			
			System.out.println(1/0.0);
			System.out.println(0/0);
			System.out.println(1/0);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Exception Handled");
		}
		System.out.println("Main End");

	}

}
