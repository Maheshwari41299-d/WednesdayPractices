package Runtimepolymorphism;
class Payment 
{
	void cash()
	{
		System.out.println("Processing payment...");
	}
}
class ScanQRcode extends Payment
{
	void cash()
	{
		System.out.println("Scan QR code do payment ");
	}
}
class Banktransfer extends Payment
{
	void cash()
	{
	   System.out.println("Select bankaccount do payment");
	}
}
class Payanyone extends Payment
{
	void cash()
	{
		System.out.println("Select mobile no do payment");
	}
}
class Googlepay
{
	static void pay(Payment p)
	{
		p.cash();
	}
}
class Users0
{
    public static void main(String[] args) 
	{
	   	ScanQRcode s= new ScanQRcode();
		Googlepay.pay(s);
		Banktransfer b= new Banktransfer();
		Googlepay.pay(b);
		Payanyone p= new Payanyone();
		Googlepay.pay(p);
	}
}
