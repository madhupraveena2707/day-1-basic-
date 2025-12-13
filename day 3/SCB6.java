import java.util.Scanner;

public class SCB6{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        if(marks<=35)
            System.out.println("Fail");
        else
            System.out.println("Pass");
    }
}