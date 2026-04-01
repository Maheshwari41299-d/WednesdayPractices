package Runtimepolymorphism;
class Transcation 
{
	void transcation()
	{
		System.out.println("transcation is successfully");
	}
}
class Bank extends Transcation
{
	void transcation()
	{
		System.out.println("Bank transcation is successfully");
	}
}
 class Deposit extends Transcation
 {
	 void transcation()
	 {
		System.out.println("Deposit is successfully");
	 }
	 
 }
 class Vyom
 {
	 static void pay(Transcation t)
	 {
		 t.transcation();
	 }
 }
 class People
 {
    public static void main(String[] args) 
	{
		Bank b= new Bank();
		Vyom.pay(b);
		Deposit d= new Deposit();
		Vyom.pay(d);
		
	}
}
