import java.util.Scanner;
public class GB6{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        if(a==b&&b==c&&c==d)
            System.out.println("Forms a Square");
        else if(a==c&&b==d)
            System.out.println("forms a Rectangle");
        else
            System.out.println("Does not forms a square or recatngle");
    }}

