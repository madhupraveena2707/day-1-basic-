import java.util.Scanner;
public class C5 {
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        int num=sc.nextInt();
        if(num>=100 && num<=999 || num<=-100 && num>=-999)
            System.out.println(num+" is 3 digit");
        else
            System.out.println(num+" is not 3 digit");
        sc.close();
    }
}

