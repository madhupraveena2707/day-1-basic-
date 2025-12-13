import java.util.Scanner;
public class C19{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int num2=sc.nextInt();
        int c=num*num2;
        if(c>0)
            System.out.println(c+" is Positive");
        else
            System.out.println(c+" is Negative");
    }
}