package Multithreading;
class Mythr1 extends Thread{
    public Mythr1(String name)
    {
        super(name);
    }
    public void run()
    {
        while (true) {
            System.out.println("Thank You " + this.getName());
        }
    }

}
public class Thread_priorities {
    public static void main(String[] args) {
        //Ready Queue : T1 T2 T3 T4 T5
        Mythr1 t1 = new Mythr1("Naru1");
        Mythr1 t2 = new Mythr1("Naru2");
        Mythr1 t3 = new Mythr1("Naru3");
        Mythr1 t4 = new Mythr1("Naru4");
        Mythr1 t5 = new Mythr1("Naru5 (Most Important)");
        t5.setPriority(Thread.MAX_PRIORITY);
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        t3.setPriority(Thread.MIN_PRIORITY);
        t4.setPriority(Thread.MIN_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();




    }
}
