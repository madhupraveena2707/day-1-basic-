import java.util.Scanner;
public class YB5{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        int month=sc.nextInt();
        if(year<=0 || month<=0||month>12)
        {
            System.out.println("Invalid date");
            return;
        }
        int day=0;
        switch(month){
            case 1:
            case 3:
            case 5:
            case 7:
             case 8:
             case 10:
            case 12:
                day=31;
                break;
            case 4:case 6:case 9: case 11:
                day=30;
                break;
            case 2:
                if(year%400==0||year%4==0 && year%100!=0)
                    day=29;
                else
                    day=28;
                break;
            default:
                System.out.println("Invalid");
        }
        System.out.println("Valid date");
        System.out.println(day);
    }}


