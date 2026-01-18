package Workshop_11;

public class Rectangle  extends Shape implements Drawable
{
    private double l;
    private double b;
    
    public Rectangle(double l, double b)
    {
        this.l = l;
        this.b = b;
    }
    
    public void getL()
    {
        this.l = l;
    }
    
    public void getB()
    {
        this.b = b;
    }
    
    @Override
    public double calArea()
    {
        return this.l * this.b;
    }
    
    @Override
    public double calPeri()
    {
        return 2 * (this.l + this.b);
    }
    
    @Override
    public String disShape()
    {
        return "\nIt is a Rectangle with \nLength : "+this.l+"\nBreadth : "+this.b+"\nArea : "+calArea()+"\nPerimeter : "+calPeri();
    }
    
    @Override
    public void draw()
    {
        System.out.println("This draws the rectangle");
    }
}