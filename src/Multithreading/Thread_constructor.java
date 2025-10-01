package Multithreading;
class Mythr extends Thread{
    public Mythr (String name)
    {
        super(name);
    }
    public void run()
    {
        int i=34;
        System.out.println("Thank you");
        //while(i<10)
        //{
        //    System.out.println("I am a thread");
        //}
    }
}
public class Thread_constructor {
    public static void main(String[] args) {
        Mythr t1 = new Mythr("Naru");
        Mythr t2 = new Mythr("Narayani");
        t1.start();
        t2.start();
        System.out.println("The id of the thread is "+ t1.getId());
        System.out.println("The id of the thread is "+ t2.getId());
        System.out.println("The name of the thread is " + t1.getName());
        System.out.println("The name of the thread is " + t2.getName());



    }
}
