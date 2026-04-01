package Multilevel;
class Bank 
{
	void open()
	{
		System.out.println("Bank is open");
	}
}
class Account extends Bank
{
	void deposit()
	{
		System.out.println("Money is deposited");
	}
}
class Saccount extends Account
{
	void interest()
	{
		System.out.println("Interest added to savings");
   }  
public static void main(String[] args) 
	{
	  Saccount s= new Saccount();
	  s.open();
	  s.deposit();
	  s.interest();	
	}
}
