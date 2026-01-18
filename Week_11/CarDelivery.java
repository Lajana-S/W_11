package Week_11;

public class CarDelivery extends Delivery implements Notification
{
    private static final double perKm = 100;
    private static final double minPerKm = 1.7;
    
    public CarDelivery (int id, double dis, String piLoc, String drLoc)
    {
        super(id, dis, piLoc, drLoc);
    }
    
    @Override
    public double calCharge()
    {
        return super.getDis() * perKm;
    }
    
    @Override
    public double esTime(){
        return super.getDis() * minPerKm;
    }
    
    
    @Override
    public void notify(String message)
    {
        System.out.println(message+" delivery through car is recieved.");
    }
}