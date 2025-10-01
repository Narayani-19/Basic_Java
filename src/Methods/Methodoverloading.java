package Methods;

public class Methodoverloading {
    static void change2(int [] arr)
    {
        arr[0]=98;
    }
    static void wish()
    {
        System.out.println("Good Morning Guys");
    }
    static void wish(int a) //a is parameter
    {
        System.out.println("Good Morning " + a + " Guys");
    }
    public static void main(String[] args) {
//        int [] marks ={52, 75, 98, 94, 90};
//        change2(marks);
//        System.out.println("The vale of marks[0] after running the method is " +  marks[0]);
            //METHODOVERLOADING
        wish();
        wish(200); //200 is argument


    }
}
