package Conditionals;
import java.util.Scanner;
public class Ifelse {
    public static void main(String[] args) {
//        int age =10;
//        if(age>=18)
//        {
//            System.out.println("Yes boy you can drive!");
//        }
//        else
//        {
//            System.out.println("No boy you cannot drive!");
//        }

        //EXAMPLE
        int age;
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();
        if(age>50){
            System.out.println("You are very experienced");
        }
        else if (age>40) {
            System.out.println("You are semi-experienced");
        }
        else if (age>30) {
            System.out.println("You are little experienced");
        }
        else {
            System.out.println("You are not experienced");
        }


    }
}
