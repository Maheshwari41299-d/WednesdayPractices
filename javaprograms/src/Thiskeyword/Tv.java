package Thiskeyword;
class Tv 
{
	String tvName;
	int tvCost;
	
	Tv(String tvName, int tvCost)
	{
		this.tvName=tvName;
		this.tvCost=tvCost;
	}
	public static void main(String[] args) 
	{
		Tv t1= new Tv("Sony",40000);
		Tv t2= new Tv("Panasoic",50000);
		System.out.println(t1.tvName+" "+t1.tvCost);
		System.out.println(t2.tvName+" "+t2.tvCost);
	}
}
