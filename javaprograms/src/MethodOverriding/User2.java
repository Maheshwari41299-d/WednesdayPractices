package MethodOverriding;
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
		System.out.println("Payment done through UPI");
	}
}
class Cardpayment extends Zomato
{
	void makepayment()
	{
		System.out.println("Payment done through card");
	}
}
class User2
{
   public static void main(String[] args) 
	{
		Upipayment u= new Upipayment();
		u.makepayment();
		Cardpayment c= new Cardpayment();
		c.makepayment();
	}
}
