//wap to calculate tax based on the income 
import java.util.*;
public class p9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
               System.out.println("enter your income");
        float income= sc.nextFloat();
        int tax;
        if(income<500000)
            {
                tax=0;

            }
    else if(income>500000 && income<1000000)
            {
                tax=(int)(income*0.2);
            }
            else
            {
                tax=(int)(income*0.3);
            }
                 System.out.println("the tax is "+tax);
        }
    }