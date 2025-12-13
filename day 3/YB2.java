import java.util.Scanner;
public class YB2 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        int last=year%100;
        if(last==00)
            System.out.println("Century year");
        else
            System.out.println("Not a Century year");
    }}

