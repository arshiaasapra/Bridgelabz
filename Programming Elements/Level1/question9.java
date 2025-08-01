import java.util.Scanner;

public class question9{
    public static void main(String[] args){

Scanner sc = new Scanner(System.in);
double fee = sc.nextDouble();
double discountpercent = sc.nextDouble();
double discount = (discountpercent/100)*fee;
double discountfee = fee-discount;


System.out.println("The discount amount is INR " + discount + "and final discounted fee is INR " + discountfee);

sc.close();
    }
}