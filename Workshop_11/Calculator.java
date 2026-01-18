package Workshop_11;
import java.util.Scanner;

public class Calculator
{
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        
        System.out.println("-------------------- Menu --------------------");
        System.out.println("Press 1 for Rice.");
        System.out.println("Press 2 for Maize.");
        System.out.println("Press 3 for Wheat.");
        System.out.println();
        char b = 'y';
        do
        {
            System.out.println("Enter your choice :");
            int o = s.nextInt();
        
            System.out.println("Enter the Land Area: ");
            double la = s.nextDouble();
        
            switch (o)
            {
                case 1:
                {
                    Crop r1 = new Rice(la);
                    System.out.println(r1.disCrop());
                    break;
                }
                case 2:
                {
                    Crop m1 = new Rice(la);
                    System.out.println(m1.disCrop());
                    break;
                }
                case 3:
                {
                    Crop w1 = new Rice(la);
                    System.out.println(w1.disCrop());
                    break;
                }
                default:
                {
                    System.out.println("Wrong input!!");
                }
            }
            System.out.println("Do you want to choose more? (Y/N)");
            b = s.next().charAt(0);
        }while (b == 'y' || b == 'Y');
    }
}