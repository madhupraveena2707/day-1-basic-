import java.util.Scanner;

public class SB5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 5000;
        int choice;
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println(balance);
                    break;
                case 2:
                    System.out.println("Enter the amount to deposit:");
                    int amt=sc.nextInt();
                    if(amt>=0){
                     System.out.println(balance+=amt);}
                    else
                        System.out.println("Enter valid amount");
                    break;
                case 3:
                    System.out.println("Enter the amount to withdraw:");
                    int amt2=sc.nextInt();
                    if(amt2<=balance){
                        balance-=amt2;
                        System.out.println("Withdrawed sucessfully");
                        ;}
                        else if(balance<amt2){
                        System.out.println("Inefficient balance");
                        }
                    break;
                case 4:
                    System.out.println("Exiting sucessfully");
                    break;
                default:
                    System.out.println("Enter a valid number");
}
}
} 