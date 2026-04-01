package MethodOverriding;
class Phonepay 
{
	void transcation()
	{
		System.out.println("Normal Transcation");
	}
}
class Recharge extends Phonepay
{
	void transcation()
	{
		System.out.println("Processing recharge transcation");
	}
}
class Billpayment extends Phonepay
{
	void transcation()
	{
		System.out.println("We can pay bills");
	}
}
class User1
{
   public static void main(String[] args) 
	{
		Recharge r= new Recharge();
		r.transcation();
		Billpayment b= new Billpayment();
		b.transcation();
	}
}
