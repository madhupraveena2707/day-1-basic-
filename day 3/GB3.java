import java.util.Scanner;
public class GB3 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if(a>0&&b>0)
            System.out.println("I st quadrant");
        else if(a>0 && b<0)
            System.out.println("IV th qyadrant");
        else if(a<0&&b>0)
            System.out.println("II nd quadrant");
        else if(a<0 && b<0)
            System.out.println("III rd quadrant");
        else if(a==0&&b!=0)
            System.out.println("Lies on y axis");
        else if(a!=0&&b==0)
            System.out.println("Lies on x axis");
        else
            System.out.println("Lies at origin");
    }
  }

