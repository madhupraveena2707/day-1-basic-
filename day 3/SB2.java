import java.util.Scanner;
public class SB2{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int marks=sc.nextInt();
        if(marks<0 || marks>100)
        {
            System.out.println("Invalid marks");
            return;
        }
        int  results=marks/10;
        switch(results){
            case 10:
            case 9:
                System.out.println("Grade A");
            break;
            case 8:
            case 7:
                System.out.println("Grade B");
            break;
            case 6:
            case 5:
                System.out.println("Grade C");
                break;
            case 4:
                System.out.println("Fail");
                break;
            default:
                System.out.println("Fail");
        }
    }
}