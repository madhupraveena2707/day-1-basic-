import java.util.Scanner;

public class SCB19{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Total data pack:");
        int data = sc.nextInt();
        System.out.println("Data Consumed:(MB)");
        int data1=sc.nextInt();
        int last=data-data1;
        if(last<0)
            System.out.println("Data Over");
        else if(data1 <=data/2)
            System.out.println("50% consumed");
        else
            System.out.println("Low data");
    }
}
