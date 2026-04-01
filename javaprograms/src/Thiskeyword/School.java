package Thiskeyword;
class School
{ 
	String sName;
	int sStrength;
	School(String sName, int sStrength)
	{
		this.sName=sName;
		this.sStrength=sStrength;
	}
	public static void main(String[] args) 
	{
		School s1= new School("BGS",20000);
		School s2= new School("GOVT",50000);
		System.out.println(s1.sName+" "+s1.sStrength);
		System.out.println(s2.sName+" "+s2.sStrength);
	}
}
