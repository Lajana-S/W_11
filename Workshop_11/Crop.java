package Workshop_11;

public abstract class Crop
{
    private String name;
    private String season;
    private double larea;
    
    public Crop (double larea)
    {
        this.larea = larea;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public String getSeason()
    {
        return this.season;
    }
    
    public double getLarea()
    {
        return this.larea;
    }
    
    abstract double calYield();
    abstract double calWater();
    public String disCrop()
    {
        return "Crop Info :\ncrop Name : "+this.name+"\nSeason : "+this.season+"\nLand Area : "+this.larea;
    }
}