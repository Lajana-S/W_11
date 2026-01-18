package Workshop_11;

public class Wheat extends Crop implements Transportable
{    
    public Wheat(double larea)
    {
        super(larea);
    }
    
    @Override
    public String getName()
    {
        return "Wheat";
    }
    
    @Override
    public String getSeason()
    {
        return "Winter";
    }
    
    public String getWater()
    {
        return "Moderate";
    }
    
    @Override
    public double calYield()
    {
        return 12 * getLarea();
    }
    
    @Override
    public double calWater()
    {
        return 8 * getLarea();
    }
    
    @Override
    public String disCrop()
    {
        return "Crop Info :\nCrop Name : "+super.getName()+"\nSeason : "+super.getSeason()+" crop\nWater Requirement : "+getWater()+" water requirement\nLand Area : "+super.getLarea()+" hectar\nTotal Yield : "+calYield()+" grams\nWater Required : "+calWater()+" liter\nTransport Method : "+transportMethod()+"\nTransport Cost : Rs."+transportCost();
    }
    
    @Override
    public double transportCost()
    {
        return calYield() * 33.17;
    }
    
    @Override
    public String transportMethod()
    {
        return "Tractor";
    }
}