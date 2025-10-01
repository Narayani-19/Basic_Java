package Errors;
import java.util.Scanner;
public class Specific_exception {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] marks = new int[3];
        marks[0]=90;
        marks[1]=78;
        marks[2]=100;
        System.out.println("Enter the array index");
        int ind = sc.nextInt();

        System.out.println("Enter the number you want to divide with");
        int number = sc.nextInt();
        try{
            System.out.println("The value at array index entered is: "+ marks[ind]);
            System.out.println("The value of array-value/number is:  "+marks[ind]/number);
        }
        catch (ArithmeticException e)
        {
            System.out.println("Arthimaetic exception occured!");
            System.out.println(e);
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array Index Out of Bounds Exception ocurred!");
            System.out.println(e);
        }

        catch (Exception e)
        {
            System.out.println("Some other exception occured!");
            System.out.println(e);
        }


    }
}
