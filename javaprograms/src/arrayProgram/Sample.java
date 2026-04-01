package arrayProgram;

public class Sample {

	public static void main(String[] args) 
	{  
		int[] ar= {7,9,6,18,45};
		int key=18;
		search(ar,key);
	}
	static void search(int[] ar, int key)
	{
		for(int i=0; i<ar.length;i++)
		{
			if(ar[i]==key)
			{
			   System.out.println("key is present");
				return;
			}
		}
		System.out.println("key is not presentt");
	}
}