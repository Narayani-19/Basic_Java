package Multithreading;
class Mynewthr1 extends Thread{
    public void run()
    {
        int i =-0;
        while (i<10) {
            System.out.println("Thank You ");
            i++;
        }
    }

}

class Mynewthr2 extends Thread{

    public void run()
    {
        int i=0;
        while (i<5) {
            System.out.println("Your most welcome!!!!");
            i++;
        }
    }

}
public class Thread_methods {
    public static void main(String[] args) {
        Mynewthr1 t1 = new Mynewthr1();
        Mynewthr2 t2 = new Mynewthr2();
        t1.start();
        try{
            t1.join();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        t2.start();


    }
}
