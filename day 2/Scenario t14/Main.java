/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Scanner;
public class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int pen_price=sc.nextInt();//10
        int buy=sc.nextInt();//12
        int bought=buy/5;//2
        int buy2=(bought*3)+(buy%5);
        int price=buy2*pen_price;
        System.out.println("Pay For:"+buy2+"\n"+"Amount:"+price);
    }
}


