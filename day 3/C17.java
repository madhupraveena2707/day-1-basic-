import java.util.Scanner;
public class C17{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int num2=sc.nextInt();
        int last=num%10;
        int last2=num2%10;
        if(last==last2)
            System.out.println("True");
        else
            System.out.println("False");
    }
}