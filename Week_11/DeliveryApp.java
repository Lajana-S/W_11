package Week_11;

public class DeliveryApp
{
    public static void main(String[] args)
    {
        Delivery b1 = new BikeDelivery(202, 34, "Lazimpat", "Godawari");
        System.out.println(b1.calCharge());
    }
}