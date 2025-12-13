import java.util.Scanner;
public class C8{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=a%10;
        if(b%3==0)
            System.out.println(a+" is divisible");
        else
            System.out.println(a+" is not divisible");
        sc.close();
    }
}

