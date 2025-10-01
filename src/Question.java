import java.util.Scanner;
public class Question {
    public static void main(String[] args) {
        System.out.println("Taking input of the marks from the user out of 100:-");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks in subject 1:-");
        int m1 = sc.nextInt();
        System.out.println("Enter marks in subject 2:-");
        int m2 = sc.nextInt();
        System.out.println("Enter marks in subject 3:-");
        int m3 = sc.nextInt();
        System.out.println("Enter marks in subject 4:-");
        int m4 = sc.nextInt();
        System.out.println("Enter marks in subject 5:-");
        int m5 = sc.nextInt();
        float marks = m1+m2+m3+m4+m5;
        System.out.println("Total marks is:");
        System.out.println(marks);
        float percentage = (marks/500)*100;
        System.out.println("The percentage of marks secured is:-" + percentage);




    }
}