package ExceptionHandlig;

public class Sample1 {

	public static void main(String[] args) {
		System.out.println("Main Start");
		try {
			int a= 20/0;
			System.out.println(a);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Handled");
		}
		System.out.println("Main End");

	}

}
