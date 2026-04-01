package MethodHiding;
class Zomato 
{
	void makepayment()
	{
		System.out.println("Make normal payment");
	}
}
class Upipayment extends Zomato
{
	void makepayment()
	{
		super.makepayment();
		System.out.println("Upi payment is done");
	}
}
class Cardpayment extends Zomato
{
	void makepayment()
	{
		super.makepayment();
		System.out.println("Card payment is done");
	}
}
class User6
{
	public static void main(String[] args) 
	{
		Cardpayment c= new Cardpayment();
		c.makepayment();
	}
}
