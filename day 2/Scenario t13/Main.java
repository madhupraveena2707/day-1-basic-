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
        int mango_price=sc.nextInt();//20
        int buy=sc.nextInt();//10
        int last=buy/3;
        int tot=buy+last;
        int price=mango_price*buy;
        System.out.println("Total mangoes:"+tot+"\n"+"Amount:"+price);
    }
}

