package Constructor;
class School
{ 
	String sName;
	int sStrength;
	School(String n, int a)
	{
		sName=n;
		sStrength=a;
	}
	public static void main(String[] args) 
	{
		School s1= new School("BGS",20000);
		School s2= new School("GOVT",50000);
		System.out.println(s1.sName+" "+s1.sStrength);
		System.out.println(s2.sName+" "+s2.sStrength);
	}
}
