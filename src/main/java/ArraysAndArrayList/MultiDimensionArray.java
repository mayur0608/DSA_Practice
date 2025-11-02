package ArraysAndArrayList;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class MultiDimensionArray {
    public static void main(String[] args) {

        Scanner in =new Scanner(System.in);
        //int[][]  arr= new int[3][];

        /*int[][] arr = {
                {1,2,3}, //0th index
                {4,5}, //1st index
                {6,7,8,9} //2nd index
        };
*/
        //input
        int[][] arr = new int[3][3];
        System.out.println(arr.length);
//input
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
              arr[row][col]= in.nextInt();
            }
        }

        //output
        /*for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }
*/
      /*  //way 2
        for (int row = 0; row < arr.length; row++) {

            System.out.println(Arrays.toString(arr[row]));
        }*/

        //way 3
        //enhanced for loop
        for(int[] a: arr)
        {
            System.out.println(Arrays.toString(a));
        }

    }
}
