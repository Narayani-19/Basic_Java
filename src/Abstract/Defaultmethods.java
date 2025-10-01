package Abstract;

interface MyCamera
{
    void takesnap();
    void recordvlogs();
    default void recordingin4k()  //we are not forced to use this methods
    {
        System.out.println("Recording in 4k!!");
    }
}

interface MyWifi
{
    String[] getnetworks();
    void connectTonetwork(String network);
}
class Mycellphone {
    void callNumber(int phonenumber) {
        System.out.println("Calling " + phonenumber);
    }

    void pickcall() {
        System.out.println("Connecting...");
    }
}

class Mysmartphone extends Mycellphone implements MyWifi,MyCamera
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

public class Defaultmethods {
    public static void main(String[] args) {
        Mysmartphone ms = new Mysmartphone();
        ms.recordingin4k();
        String[] ar = ms.getnetworks();
        for(String item: ar)
        {
            System.out.println(item);
        }
    }
}
