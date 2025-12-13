import java.util.Scanner;
public class CB5{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().toLowerCase().charAt(0);
        char ch2=sc.next().toLowerCase().charAt(0);
        if(ch==ch2)
            System.out.println("Equal");
        else 
            System.out.println("Not Equal");
    }
}
