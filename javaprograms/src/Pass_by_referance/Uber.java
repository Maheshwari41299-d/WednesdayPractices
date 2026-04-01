package Pass_by_referance;

class Vehicle
{
    void auto()
    {
        System.out.println("Auto pet");
    }
}

class Userpet
{
    static void driverDetails(Vehicle d1)
    {
        d1.auto();
    }
}

class Uber
{
    public static void main(String[] args)
    {
        Vehicle v = new Vehicle();
        Userpet.driverDetails(v);
    }
}
