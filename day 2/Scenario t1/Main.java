/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    double originalprice=sc.nextDouble();//1000
	    double discount=sc.nextDouble();//10
	    double price=((discount/100.0)*originalprice);//100
		System.out.println("Discount Amount:"+price);
		double pay=originalprice-price;
		System.out.println("Final Amount:"+pay);
	}
}
