package MethodHiding;
class Phonepay 
{
	void transcation()
	{
		System.out.println("Normal transcation");
	}
}
class Recharge extends Phonepay
{
	void transcation()
	{
		super.transcation();
		System.out.println("We can recharge using phonepay");
	}
}
class Billpayment extends Phonepay
{ 
	void transcation()
	{
		super.transcation();
		System.out.println("We can pay bills");
	}
}
class User5
{
    public static void main(String[] args) 
	{
		Billpayment b= new Billpayment();
		b.transcation();
	}
}
