package Inheritance;
class A{
    public int naru(){
        return 9;
    }

    public void meth2(){
        System.out.println(" I am method 2 of class A");
    }
}

class B extends A{
    public void meth2(){
        System.out.println("I am method 2 of class B");
    }
    public void meth3(){
        System.out.println("I am method 3 of class b");
    }
}

public class Method_overriding {
    public static void main(String[] args) {
        A a = new A();
        a.meth2();

        B b = new B();
        b.meth2();
    }
}
