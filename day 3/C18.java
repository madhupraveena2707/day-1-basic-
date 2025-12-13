import java.util.Scanner;
public class C18{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num>=0 && num<=9)
            System.out.println(num+" is single digit");
        else if(num>=10 && num<=99)
            System.out.println(num+" is two digit");
        else if(num>=100 && num<=999)
            System.out.println(num+" is three digit");
    }
}