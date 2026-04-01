package ExceptionHandlig;

public class Arrays {

	public static void main(String[] args) {
		int [] ar= {1,2};
		System.out.println("Main starts");
		try {
			System.out.println(ar[2]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("invalid index");
		}
		

	}

}
