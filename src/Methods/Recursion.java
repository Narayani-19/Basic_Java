package Methods;
import java.util.Scanner;
public class Recursion {
    static int factorial(int n)
    {
        if(n==0||n==1)
        {
            return 1;
        }
        else
        {
            return n* factorial(n-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x;
        System.out.println("Enter the number you want factorial of:-");
        x = sc.nextInt();
        System.out.println("The factorial of " + x + " is " + factorial(x));


    }
}
