import java.util.Scanner;

public class SCB1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        if (amount <= 999)
            System.out.println("To pay: " + amount * (10 / 100.0));
        else if (amount >= 1000 && amount <= 1999)
            System.out.println("To pay: " + amount * (20 / 100.0));
        else if (amount >= 2000 && amount <= 3999)
            System.out.println("To pay: " + amount * (40 / 100.0));
        else
            System.out.println("To pay: " + amount * (50 / 100.0));
    }
}
