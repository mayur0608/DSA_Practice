package BasicProg;

import java.util.Scanner;

public class BasicProg {

    public static void main(String[] args) {
        //nth fibonacci number
        int a=0,b=1,count=2;
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the number");
        int n= in.nextInt();

        for ( count = 2; count < n; count++) {
            int temp=b;
            b=b+a;
            a=temp;
            //System.out.println("The fibonacci series is ");
            System.out.print(  b+ " ");
        }
       /*while(count<=n)
       {
           int temp =b;
           b=b+a;
           a=temp;
           count++;
           System.out.print(b+ " ");
       }*/

    }
}
