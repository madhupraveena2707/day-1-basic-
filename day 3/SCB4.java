import java.util.Scanner;

public class SCB4{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int battery = sc.nextInt();
        if(battery<=20)
            System.out.println("low battery");
        else if(battery==50)
            System.out.println("50% consumed");
        else if(battery==100)
            System.out.println("100% battery full");
    }
}