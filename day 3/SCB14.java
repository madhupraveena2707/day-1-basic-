import java.util.Scanner;

public class SCB14 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int age=sc.nextInt();
        if(age<=10)
            System.out.println("rupees: 5");
        else if(age>=15 && age<=60)
            System.out.println("rupees :30");
        else if(age>=60)
            System.out.println("rupees:60");
        
    }
}
