package Abstract;
interface MyCamera2
{
    void takesnap();
    void recordvlogs();
    default void recordingin4k()  //we are not forced to use this methods
    {
        System.out.println("Recording in 4k!!");
    }
}

interface MyWifi2
{
    String[] getnetworks();
    void connectTonetwork(String network);
}
class Mycellphone2 {
    void callNumber(int phonenumber) {
        System.out.println("Calling " + phonenumber);
    }

    void pickcall() {
        System.out.println("Connecting...");
    }
}

class Mysmartphone2 extends Mycellphone2 implements MyWifi2,MyCamera2
{
    public void takesnap()
    {
        System.out.println("taking snap!!");
    }

    public void recordvlogs()
    {
        System.out.println("taking videos..");
    }

    public void recordingin4k()
    {
        System.out.println("taking snap and recording in 4k!!"); //we can overwrite a default method
    }
    public String[] getnetworks()
    {
        System.out.println("setting list of networks..");
        String[] networklist = {"Naru","Tina","Mina"};
        return networklist;
    }
    public void connectTonetwork(String network)
    {
        System.out.println("Connecting to " + network);
    }
}

public class Poly_in_Interfaces {
    public static void main(String[] args) {

        MyCamera2 cam1 = new Mysmartphone2();

        }
    }

