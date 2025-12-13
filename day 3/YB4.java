import java.util.Scanner;
public class YB4 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        int year2=sc.nextInt();
        int last=year%100;
        int last2=year2%100;
        if(last==last2)
            System.out.println("Equal");
        else
            System.out.println("Not Equal");
    }}

