import java.util.Scanner;
public class C14{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num%3==0 && num%5==0)
            System.out.println(num+" is divisible");
        else
            System.out.println(num+" is not divisible");
        sc.close();
    }
}