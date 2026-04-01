package Runtimepolymorphism;
      class Payments1
		{
			void Paymentprocess()
			{
				System.out.println("Processing payment...");
			}
		}
		class Creditcard extends Payments1
		{
			void Paymentprocess()
			{
				System.out.println("Credit card payment processing");
			}
		}
		class Debitcard extends Payments1
		{
			void Paymentprocess()
			{
			   System.out.println("Debit card payment processing");
			}
		}
		class Upipayment extends Payments1
		{
			void Paymentprocess()
			{
				System.out.println("Upiayment is Processing");
			}
		}
		class Amazon
		{
			static void pay(Payments1 p)
			{
				p.Paymentprocess();
			}
		}
		class User5 {

			public static void main(String[] args)
				{
				   	Creditcard c= new Creditcard();
					Amazon.pay(c);
					Debitcard d= new Debitcard();
					Amazon.pay(d);
					Upipayment u= new Upipayment();
					Amazon.pay(u);
				}
		


	}
