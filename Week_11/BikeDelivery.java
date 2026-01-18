package Week_11;

public class BikeDelivery extends Delivery implements Notification
{
    // final keyword means the value can't be updated
    private static final double perKm = 50;
    private static final double minPerKm = 3;
    
    public BikeDelivery (int id, double dis, String piLoc, String drLoc)
    {
        super(id, dis, piLoc, drLoc);
    }
    
    @Override
    public double calCharge()
    {
        return super.getDis() * perKm;
    }
    
    @Override
    public double esTime()
    {
        return super.getDis() * minPerKm;
    }
    
    @Override
    public void notify(String message)
    {
        System.out.println(message+" delivery through bike is recieved.");
    }
}