package Pass_by_referance;
class Products 
{
	void shampoo()
	{
		System.out.println("shampoo");
	}
}
class Users1
{
	static void clearshampoo(Products P2)
	{
	   P2.shampoo();	
    }
}
class Shoppingmall
{
	public static void main(String[] args) 
	{
		Products p= new Products();
		Users1.clearshampoo(p);
	}
}
