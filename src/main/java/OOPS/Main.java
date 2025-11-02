package OOPS;

import java.util.Arrays;

public class Main
{
    public static void main(String[] args) {
      /*  int[] rno = new int[5];
        float[] marks = new float[5];
        String[] name= new String[5];*/
        Student[] students = new Student[5];

        //Student mayur = new Student();
        //System.out.println(mayur);


//        mayur.rollNo =41;
//        mayur.marks=45.55f;
//        mayur.name= "Mayur Baghla";
//    System.out.println(mayur.rollNo);
//        System.out.println(mayur.name);
//        System.out.println(mayur.marks);


        Student Anshika = new Student(24,"Anshika Chuchra", 34.55f);
        System.out.println(Anshika.rollNo);
        ///new keyword does the dynamic memory Allocation
        //System.out.println(Arrays.toString(students));
    }

}
 class Student {
    //datatype for every single student
    int rollNo;
     String name;
     float marks;

     Student(int rollNo,String Name,float marks)
     {
         this.rollNo= rollNo;
         this.name=name;
         this.marks=marks;
     }

}
