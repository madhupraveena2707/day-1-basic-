import java.util.Scanner;

public class SCB15 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int speed=sc.nextInt();
        if(speed>=100)
            System.out.println("OverSpeed");
        else 
            System.out.println("Normal spped");
        
    }
}

