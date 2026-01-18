package Workshop_11;

public class Circle extends Shape implements Drawable
{
    private double r;
    
    public Circle(double r)
    {
        this.r = r;
    }
    
    public void getR()
    {
        this.r = r;
    }
    
    @Override
    public double calArea()
    {
        return 3.1415 * r * r;
    }
    
    @Override
    public double calPeri()
    {
        return 4 * 3.1415 * r;
    }
    
    @Override
    public String disShape()
    {
        return "\nIt is a Circle with \nRadius : "+this.r+"\nArea : "+calArea()+"\nPerimeter : "+calPeri();
    }
    
    @Override
    public void draw()
    {
        System.out.println("This draws the circle.");
    }
}