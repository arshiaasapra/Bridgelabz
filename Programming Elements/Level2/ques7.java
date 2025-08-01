import java.util.Scanner;
class IntOperation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of a,b and c: ");
        int a= sc.nextInt();
        int b= sc.nextInt();
        int c= sc.nextInt();
        int result=a+b*c;
        int result2=a*b+c;
        int result3=c+a/b;
        System.out.println("The result of Int operations are "+result+", "+result2+", and"+result3);
        sc.close();


    }
}