package Methods;

public class Varargs {
    static int sum(int ...arr)
    {
        //available as int[] arr;
        int result=0;
        for(int a: arr)
        {
            result+=a;
        }
        return result;
         }
    public static void main(String[] args) {
        System.out.println("Welcome to varargs tutorials:-");
        System.out.println("The sum of 6 and 3 is:-" + sum(6,3));
        System.out.println("The sum of 8,9,and 3 is:-" + sum(8,9,3));
        System.out.println("The sum of 1,5,4,20 is:-" + sum(1,5,4,20));
    }
}
