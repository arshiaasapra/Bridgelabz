import java.util.Scanner;

public class question8{
    public static void main(String[] args){

Scanner sc = new Scanner(System.in);

double km=sc.nextDouble();
double miles= 1.6*km;


System.out.println("The total mile is " + miles + "mile for the given " + km);

sc.close();
    }
}