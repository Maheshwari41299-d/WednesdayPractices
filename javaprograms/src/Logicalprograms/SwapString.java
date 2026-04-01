package Logicalprograms;

public class SwapString {

	public static void main(String[] args) {
		String s= "parivala";
		char[] ar= s.toCharArray();
       for(int i=0;i<=ar.length-1;i=i+2)
       {
    	   char ch1= ar[i];
    	   char ch2= ar[i+1];
    	   ar[i]=ch2;
    	   ar[i+1]=ch1;
       }
        String str= new String(ar);
        System.out.println(str);
	}

}
