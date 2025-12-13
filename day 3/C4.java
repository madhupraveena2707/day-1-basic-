import java.util.Scanner;
public class C4{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=b-a;
        if(c%2==0)
            System.out.println(c+" is even");
        else
            System.out.println(c+" is odd");
        sc.close();
    }
}