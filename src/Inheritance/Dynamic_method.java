package Inheritance;

import com.sun.java.accessibility.util.AccessibilityListenerList;

import javax.xml.transform.Source;
import java.util.logging.SocketHandler;

class Phone{
    public void Showtime()
    {
        System.out.println("Time is 8am...");
    }
    public void on()
    {
        System.out.println("Turning on Phone");
    }
}

class Smartphone extends Phone
{

    public void music()
    {
        System.out.println("Playing Music");
    }
    public void on()
    {
        System.out.println("Turning on Smartphone");
    }
}
public class Dynamic_method {
    public static void main(String[] args) {
//        Phone obj= new Phone();
//        Smartphone smobj = new Smartphone();
//        obj.name();


        Phone obj = new Smartphone(); //alllowed as Smartphone is subclass of phone
        obj.Showtime();;
        obj.on();
        //obj.music();  //not allowed
    }
}
