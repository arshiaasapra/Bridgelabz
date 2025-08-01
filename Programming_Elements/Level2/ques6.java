import java.util.Scanner;
public class ques6
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.print("Enter the number: ");
		float a=sc.nextFloat();
		System.out.print("Enter the number: ");
		float b=sc.nextFloat();
		float division=a/b;
		float modulo=a%b;
		System.out.println("The Quotient is "+division + " and Reminder is " + modulo + " of two number " + a + " and " + b);
		sc.close();
	}
}
