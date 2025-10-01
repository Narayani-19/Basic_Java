package Errors;
import java.util.Scanner;
public class Nested_trycatch {
    public static void main(String[] args) {
        int [] marks = new int[3];
        marks[0]=90;
        marks[1]=78;
        marks[2]=100;
        Scanner sc = new Scanner(System.in);
        Boolean flag = true;
        while(flag) {
            System.out.println("Enter the value of the index");
            int ind = sc.nextInt();
            try {
                System.out.println("Welcome to nested try catch");
                try {
                    System.out.println(marks[ind]);
                    flag = false;
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Sorry this index does not exist");
                    System.out.println("Exception level 2");
                }

            } catch (Exception e) {
                System.out.println("Exception in level 1");
            }
        }
        System.out.println("Thanks for using the program");
    }
}
