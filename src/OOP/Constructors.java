package OOP;


class MyMainEmployee{
    private int ID;
    private String name;
    public MyMainEmployee() //CONSTRUCTOR
    {
        ID=90;
        name="Narayani Kundu";
    }

    public MyMainEmployee(String myname,int myid) //CONSTRUCTOR Can also get argument
    {
        ID= myid;
        name= myname;
    }



    public void setName(String n) {name =n;}
    public String getName() {return name;}
    public void setID(int n) {ID = n;}
    public int getID() {return ID;}
}
public class Constructors {
    public static void main(String[] args) {
        MyMainEmployee naru = new MyMainEmployee("Narayani Kundu",60);
        MyMainEmployee Naru = new MyMainEmployee();

        System.out.println(naru.getName());
        System.out.println(naru.getID());
        System.out.println(Naru.getName());
        System.out.println(Naru.getID());

    }
}
