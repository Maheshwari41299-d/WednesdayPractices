package Constructor;
class Cloth
{
	String clothColor;
	String clothName;
	int clothCost;
	Cloth(String c, String n, int a)
		{
		clothColor=c;
		clothName= n;
		clothCost= a;
		
		}
	public static void main(String[] args) 
	{
		Cloth C1 = new Cloth("white","Avasa",950);
		Cloth C2 = new Cloth("red","AllenSolly",9000);
		System.out.println(C1.clothColor+" "+C1.clothCost+" "+C1.clothName);
		System.out.println(C2.clothColor+" "+C2.clothCost+" "+C2.clothName);
	}
}
