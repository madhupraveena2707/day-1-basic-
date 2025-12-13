import java.util.Scanner;

public class SCB8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int pin = 2707;
        int user=sc.nextInt();
        if(pin==user)
            System.out.println("Withdraw processing");
        else
            System.out.println("Enter correct pin");
        
    }
}