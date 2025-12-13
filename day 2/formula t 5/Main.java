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
	   double x1=sc.nextDouble();
	   double y1=sc.nextDouble();
	   double x2=sc.nextDouble();
	   double y2=sc.nextDouble();
	double distance=Math.sqrt((x2-x1)*(x2-x1)+(y2-y1)*(y2-y1));
	System.out.println(distance);
	}
}
