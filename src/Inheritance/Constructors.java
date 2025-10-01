package Inheritance;
class Base1{
    Base1()
    {
        System.out.println("I am a constructor");
    }
    Base1(int x)
    {
        System.out.println("I am an overloaded constructor with value of x as:- " + x);
    }
}

class Derived1 extends Base1
{
    Derived1()
    {
        //super(0);
        System.out.println("I am a derived constructor");
    }
    Derived1(int x,int y)
    {
        super((x));
        System.out.println("I am an overloaded constructor with value of y as:- "+y);
    }
}

class Childofderived extends Derived1
{
    Childofderived()
    {
        System.out.println("I am a child of derived constructor");
    }
    Childofderived(int x,int y,int z)
    {
        super(x,y);
        System.out.println("I an overloaded constructor of derived with value of z as: " + z);
    }
}
public class Constructors {
    public static void main(String[] args) {
        //Base1 b = new Base1();
        //Derived1 d = new Derived1();
        //Derived1 c = new Derived1(19,30);
        //Childofderived cd = new Childofderived();
        Childofderived cd1 = new Childofderived(30,60,90);

    }

}
