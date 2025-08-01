import java.util.Scanner;
public class question14
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.print("Enter the distance in feet: ");
		int distanceInFeet=sc.nextInt();
		int distanceInYard=distanceInFeet*3;
		int distanceInMile=distanceInYard*1760;
	
		System.out.println("Distance in yards " +distanceInYard+"\n"+ "Distance in mile "+distanceInMile);
		sc.close();
	}
}