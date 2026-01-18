package Workshop_11;

public class Maize extends Crop implements Transportable
{
    public Maize(double larea)
    {
        super(larea);
    }
    
    @Override
    public String getName()
    {
        return "Maize";
    }
    
    @Override
    public String getSeason()
    {
        return "Hill-friendly";
    }
    
    public String getWater()
    {
        return "Low";
    }
    
    @Override
    public double calYield()
    {
        return 5 * getLarea();
    }
    
    @Override
    public double calWater()
    {
        return 2 * getLarea();
    }
    
    @Override
    public String disCrop()
    {
        return "Crop Info :\nCrop Name : "+super.getName()+"\nSeason : "+super.getSeason()+" crop\nWater Requirement : "+getWater()+" water requirement\nLand Area : "+super.getLarea()+" hectar\nTotal Yield : "+calYield()+" grams\nWater Required : "+calWater()+" liter\nTransport Method : "+transportMethod()+"\nTransport Cost : Rs."+transportCost();
    }

    @Override
    public double transportCost()
    {
        return calYield() * 36.59;
    }
    
    @Override
    public String transportMethod()
    {
        return "Truck";
    }
}