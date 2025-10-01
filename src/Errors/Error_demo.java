package Errors;
import java.util.Scanner;
public class Error_demo {
    public static void main(String[] args) {
        //logical error
        //print all prime numbers between 1-10
        System.out.println(2);
        for(int i=1;i<10;i++)
        {
            System.out.println(2*i+1);
        }



        //Runtime error
        int k;
        Scanner sc = new Scanner(System.in);
        k = sc.nextInt();
        System.out.println("The integer part of 1000 divided by k is "+1000/k);

    }

}
