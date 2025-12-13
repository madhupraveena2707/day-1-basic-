import java.util.Scanner;

public class SCB18{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int litre = sc.nextInt();
        if(litre<=1000)
            System.out.println("free cost");
        else if(litre>=1001 && litre<=2000){
            System.out.println(litre*5);}
        else if(litre>10){
            int b=litre*10;
            System.out.println(b);
        }
        
    }
}