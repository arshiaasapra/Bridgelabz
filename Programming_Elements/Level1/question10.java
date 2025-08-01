import java.util.Scanner;

public class question10{
    public static void main(String[] args){

Scanner sc = new Scanner(System.in);

double height = sc.nextDouble();


double inches = height/2.54;
double feet = inches/12;



System.out.println("The height in cm is " + height + "in feet is " + feet + " and in inches is" + inches);

sc.close();
    }
}