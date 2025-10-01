package Inheritance;
class Circle{
    public int radius;
   Circle(int r)
   {
       System.out.println("I am a circle paramaterised constructor");
        this.radius=-r;
   }
    public double area()
    {
        return Math.PI*this.radius*this.radius;
    }
}

class Cylinder extends Circle{
    public int height;
    Cylinder(int r,int h)
    {
        super(r);
        System.out.println("I am a cylinder parametrised constructor");
        this.height=h;
    }
    public double volume()
    {
        return Math.PI*this.radius*this.radius*this.height;
    }
}
public class Practice_set {
    public static void main(String[] args) {
        //PROBLEM1
            //Circle objc = new Circle(12);
            Cylinder obj = new Cylinder(12,5);
    }
}
