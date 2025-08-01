
import java.util.Scanner;
public class question15{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the unit price: ");
        int unitPrice=sc.nextInt();
        System.out.println("Enter the Quantity: ");
        int quantity=sc.nextInt();
        int total=unitPrice*quantity;
        System.out.println("The total purchase price is INR "+ total+ " if the quantity"+ quantity+" and unit price is INR "+unitPrice);
        sc.close();
    }
}