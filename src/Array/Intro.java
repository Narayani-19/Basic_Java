package Array;

public class Intro {
    public static void main(String[] args) {
        int [] marks = new int[5];
        marks[0]=90;
        marks[1]=98;
        marks[2]=100;
        marks[3]=94;
        marks[4]=92;
        System.out.println(marks.length);
      //METHOD-1
        for(int i=0;i<marks.length;i++)
        {
            System.out.println(marks[i]);
        }

        //METHOD 2 for each loop
        for(int element: marks)
        {
            System.out.println(element);
        }
    }
}
