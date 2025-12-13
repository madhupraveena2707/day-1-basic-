import java.util.Scanner;

public class SCB10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a colour :");
        String colour=sc.nextLine().toLowerCase();
        if(colour.equals("red"))
        System.out.println("Stop");
        else if(colour.equals("yellow"))
            System.out.println("Ready");
        else if(colour.equals("green"))
            System.out.println("go");
        
    }
}