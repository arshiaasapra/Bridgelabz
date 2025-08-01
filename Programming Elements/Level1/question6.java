
public class question6{
    public static void main(String[] args){
        
double fee=125000;
double discountPercent =10;

double discountedamount= (discountPercent/100)*125000;
double discountfee = fee-discountedamount;


System.out.println("The discount amount is INR " + discountedamount + "and final discounted fee is INR" + discountfee);

    }
}