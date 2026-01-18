package Workshop_11;

public class Rice extends Crop implements Transportable
{
    public Rice (double larea)
    {
        super(larea);
    }
    
    @Override
    public String getName()
    {
        return "Rice";
    }
    
    @Override
    public String getSeason()
    {
        return "Monsoon";
    }
    
    public String getWater()
    {
        return "High";
    }
    
    @Override
    public double calYield()
    {
        return 2 * getLarea();
    }
    
    @Override
    public double calWater()
    {
        return 15 * getLarea();
    }
    
    @Override
    public String disCrop()
    {
        return "Crop Info :\nCrop Name : "+super.getName()+"\nSeason : "+super.getSeason()+" crop\nWater Requirement : "+getWater()+" water requirement\nLand Area : "+super.getLarea()+" hectar\nTotal Yield : "+calYield()+" grams\nWater Required : "+calWater()+" liter\nTransport Method : "+transportMethod()+"\nTransport Cost : Rs."+transportCost();
    }
    
    @Override
    public double transportCost()
    {
        return calYield() * 29.21;
    }
    
    @Override
    public String transportMethod()
    {
        return "Rickshaw";
    }
}