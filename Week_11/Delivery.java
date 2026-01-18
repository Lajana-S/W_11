package Week_11;

public abstract class Delivery
{
    private int id;
    private double dis;
    private String piLoc;
    private String drLoc;
    
    public Delivery (int id, double dis, String piLoc, String drLoc)
    {
        this.id = id;
        this.dis = dis;
        this.piLoc = piLoc;
        this.drLoc = drLoc;
    }
    
    public int getId()
    {
        return this.id;
    }
    
    public double getDis()
    {
        return this.dis;
    }
    
    public String getPiLoc()
    {
        return this.piLoc;
    }
    
    public String getDrLoc()
    {
        return this.drLoc;
    }
    
    //abstract method doesn't have body
    abstract double calCharge();
    abstract double esTime();
}