import java.util.Scanner;
public class question12
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.print("Enter the base: ");
		double base=sc.nextDouble();

		System.out.print("Enter the height: ");
		double height=sc.nextDouble();

		double area=(base*height)/2;
		double areaInInch=area*2.54;
	
		System.out.println(area+" square cenimeter "+areaInInch +" square inch");
		sc.close();
	}
}	
