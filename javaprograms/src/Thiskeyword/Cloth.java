package Thiskeyword;
class Cloth 
{
	String cName;
	String cColor;
	int cCost;
	
	Cloth(String cName, String cColor, int cCost)
	{
		this.cName=cName;
		this.cColor=cColor;
		this.cCost=cCost;
	}
	public static void main(String[] args) 
	{
		Cloth c1= new Cloth("Avasa","Red",600);
		Cloth c2= new Cloth("Allen solly","Peach",650);
		System.out.println(c1.cName+" "+c1.cColor+" "+c1.cCost);
		System.out.println(c2.cName+" "+c2.cColor+" "+c2.cCost);
	}
}
