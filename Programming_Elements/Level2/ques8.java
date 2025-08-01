import java.util.Scanner;
class DoubleOpt {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of a,b and c: ");
        double a= sc.nextDouble();
        double b= sc.nextDouble();
        double c= sc.nextDouble();
        double result=a+b*c;
        double result2=a*b+c;
        double result3=c+a/b;
        System.out.println("The result of Int operations are "+result+", "+result2+", and"+result3);

        sc.close();
    }
}