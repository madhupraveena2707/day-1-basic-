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
	    int amount=sc.nextInt();//3700
		int first=amount/2000;//1
		int second=amount%2000;//1700
		int third=second/500;//3
		int fourth=second%500;//200
		int fifth=fourth/100;//2
		System.out.println("2000 Notes:"+first+" "+"500 Notes:"+third+" "+"100 Notes:"+fifth);
	}
}
