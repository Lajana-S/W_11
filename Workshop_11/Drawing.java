package Workshop_11;

public class Drawing
{
    public static void main(String[] args)
    {
        Shape[] re = new Rectangle[2];

        re[0] = new Rectangle(17.4, 12.032);
        System.out.println(re[0].disShape());
        
        re[1] = new Rectangle(19.21, 12.39);
        System.out.println(re[1].disShape());
        
        Shape[] ci = new Circle[2];
        
        ci[0] = new Circle(7.22);
        System.out.println(ci[0].disShape());
        
        ci[1] = new Circle(13.039);
        System.out.println(ci[1].disShape());
    }
}