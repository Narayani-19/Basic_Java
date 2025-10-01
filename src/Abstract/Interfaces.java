package Abstract;

interface Bicycle
{
        int a =45;
        void applyBrake(int decrement);
        void speedup(int increment);
}

interface Hornbicycle
{
    void blowhornk3g();
    void blowhornmhn();
}
class Avoncycle implements Bicycle,Hornbicycle
{
    void blowhorn()
    {
        System.out.println("Honk...");
    }
   public void applyBrake(int decrement)
    {
        System.out.println("Applying brakes....");
    }
    public void speedup(int increment)
    {
        System.out.println("Applying speedup...");
    }
    public void blowhornk3g()
    {
        System.out.println("Blowing Horn in style...");
    }
    public void blowhornmhn()
    {
        System.out.println("Blowing Horn Continuously");
    }
}

public class Interfaces {
    public static void main(String[] args) {
        Avoncycle cyclenaru = new Avoncycle();
        cyclenaru.applyBrake(10);
        System.out.println(cyclenaru.a);
        cyclenaru.blowhornmhn();
        cyclenaru.blowhornk3g();
    }
}
