import java.util.Scanner;

public class SCB16 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        if(s.length()==10)
            System.out.println("valid");
        else
            System.out.println("Invalid");
    }}