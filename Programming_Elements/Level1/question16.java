import java.util.Scanner;
public class question16{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of Students: ");
        int n=sc.nextInt();
        int numberOfHandshake=(n*(n-1))/2;
        System.out.println("The number of possible handshakes "+numberOfHandshake);
        sc.close();

    }
}