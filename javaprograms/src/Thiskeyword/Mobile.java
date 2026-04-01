package Thiskeyword;
class Mobile 
{
	String mName;
	int mCost;
	Mobile(String mName, int mCost)
	{
		this.mName=mName;
		this.mCost=mCost;
	}
	public static void main(String[] args) 
	{
		Mobile m1= new Mobile("OPPO",25000);
		Mobile m2= new Mobile("Samsung",30000);
		System.out.println(m1.mName+" "+m1.mCost);
		System.out.println(m2.mName+" "+m2.mCost);
	}
}
