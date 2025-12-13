import java.util.Scanner;
public class GB2{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a*a+b*b==c*c ||b*b+c*c==a*a || b*b==a*a+c*c)
            System.out.println("Right angled triangle");
        else
            System.out.println("Not right angled traingle");
    }
}
