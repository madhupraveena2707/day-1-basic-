import java.util.Scanner;

public class SCB12 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a temperature :");
        double temp=sc.nextDouble();
        if(temp<=10.0)
            System.out.println("Cold");
        else if(temp>=11.0 && temp<=25.0)
            System.out.println("plesant");
        else if(temp>=26.0 && temp<=35.0)
            System.out.println("heat");
        else if(temp>35.0)
           System.out.println("heatwave");
        
    }
}
