package Abstract;

abstract class parent{
    public parent(){
        System.out.println(" I am a constructor of base");
    }
    public void sayhello()
    {
        System.out.println("Hello");
    }
    abstract public void greet();
}

class Child extends parent
{
    @Override
    public void greet()
    {
        System.out.println("Good Morning!!");
    }
}

public class Abstarctlcassmethods
{
    public static void main(String[] args) {
        Child c = new Child();
        //parent p = new parent(); //error
    }
}
