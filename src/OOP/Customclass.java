package OOP;
class Employee
{
    int id;
    int salary;
    String name;
    public void printdetails()
    {
        System.out.println("My id is "+ id );
        System.out.println("and my name is "+name);
        System.out.println("and my salary is " + salary);
    }
}
public class Customclass {
    public static void main(String[] args) {

        System.out.println("This is our custoom class:-");
        Employee naru = new Employee();//Instanciating a new employee object
        Employee binayak = new Employee();

        //Setting attributes
        naru.id=38;
        naru.name="Narayani Kundu";
        naru.salary= 300000;


        binayak.id=45;
        binayak.name="Binayak Kundu";
        binayak.salary=50000;

        //Printing attributes
//        System.out.println(naru.id);
//        System.out.println(naru.name);
        naru.printdetails();
        binayak.printdetails();


    }
}
