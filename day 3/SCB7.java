import java.util.Scanner;

public class SCB7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int current = sc.nextInt();
        if(current<=100)
            System.out.println("free cost");
        else if(current>=101 && current<=300){
            System.out.println(current*10);}
        else if(current>300){
            int b=current*10;
            System.out.println(b);
        }
        if(current>500){
            int last=current*10+500;
        System.out.println(last);
        }
        
    }
}