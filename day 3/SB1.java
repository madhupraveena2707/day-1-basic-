import java.util.Scanner;
public class SB1 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number");
        double num1=sc.nextDouble();
        System.out.println("Enter second number");
        double num2=sc.nextDouble();
        System.out.println("Enter any operator('+','-','*','/','%')");
        char ch=sc.next().charAt(0);
        double result=0;
        boolean valid=true;
        switch(ch){
            case '+':
                result=num1+num2;
                break;
            case'-':
                result=num1-num2;
                break;
            case'*':
               result=num1*num2;
               break;
            case '/':
                if(num2!=0)
                    result=num1/num2;
                else{
                    System.out.println("Cannot be divided by zero");
                    valid=false;}
                break;
            case'%':
                if(num2!=0)
                    result=num1%num2;
                else{
                    System.out.println("Cannot be divided by zero");
                    valid=false;}
                break;
            default:
                System.out.println("Invalid operator");
}
    
    if(valid)
        System.out.println(result);}
}
