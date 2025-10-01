package OOP;

class Cylinder{
    private int height;
    private  int radius;

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }
}


public class Practice_constructor {
    public static void main(String[] args) {
        Cylinder mycylinder = new Cylinder();
        mycylinder.setHeight(13);
        System.out.println(mycylinder.getHeight());
        mycylinder.setRadius(5);
        System.out.println(mycylinder.getRadius());

    }
}
