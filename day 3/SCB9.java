import java.util.Scanner;

public class SCB9 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int balance=6000;
        int amt=sc.nextInt();
        int last=amt%100;
        if(amt<=balance && last==00)
            System.out.println("Withdraw processing");
        else
            System.out.println("enter a valid amount");
        
    }
}