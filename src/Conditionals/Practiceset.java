package Conditionals;
import java.util.Scanner;
public class Practiceset {
    public static void main(String[] args) {
        //  PROBLEM1
                  Scanner sc = new Scanner(System.in);
        //        int m1, m2, m3;
        //        System.out.println("Enter your marks in Physics:-");
        //        m1 = sc.nextInt();
        //        System.out.println("Enter your marks in History:-");
        //        m2 = sc.nextInt();
        //        System.out.println("Enter your marks in Geography:-");
        //        m3 = sc.nextInt();
        //
        //        float avg = (m1 + m2 + m3) / 3.0f;
        //        System.out.println("Your overall percentage is:-" + avg);
        //        if (avg >= 40 && m1 >= 30 && m2 >= 30 && m3 >= 30)
        //        {
        //            System.out.println("Congratulations you have passed");
        //        }
        //        else {
        //            System.out.println("Sorry you have not passed");
        //        }

      //PROBLEM2
        String website = sc.next();
        if(website.endsWith(".com"))
        {
            System.out.println("This is a commercial website");
        } else if (website.endsWith(".org"))
        {
            System.out.println("This is a organisational website");
        }
        else if(website.endsWith(".in"))
        {
            System.out.println("This is Indian website");
        }


    }
}
