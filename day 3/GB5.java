import java.util.Scanner;
public class GB5{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a+b>c&&b+c>a&&c+a>b)
            System.out.println("Forms a valid traingle");
        else
            System.out.println("Does not forms a valid traingle");
    }}


