package OOP;

class MyEmployee{
   private int ID;
   private String name;

   public void setName(String n)
   {
        name =n;
   }

   public String getName()
   {
       return name;
   }

   public void setID(int n)
   {
       ID = n;
   }
    public int getID()
    {
        return ID;
    }
}

public class Accessmodifier {
    public static void main(String[] args) {
         MyEmployee naru = new MyEmployee();
//         naru.ID =20; //error as private method
//         naru.name="Narayani Kundu";


        naru.setName("Narayani Kundu");
        System.out.println(naru.getName());
        naru.setID(50);
        System.out.println(naru.getID());
    }
}
