package Multithreading;

class Practice13 extends Thread{
    public void run()
    {
        while(true)
        {
            System.out.println("Good Morning");
        }
    }
}

class Practice13d extends Thread{
    public void run()
    {
        while(true)
        {
            System.out.println("Thank You!!!");
        }
    }
}

public class Practice{
    public static void main(String[] args) {
        Practice13 p1 = new Practice13();
        Practice13d p2 = new Practice13d();
        p1.start();
        p2.start();

    }
}
