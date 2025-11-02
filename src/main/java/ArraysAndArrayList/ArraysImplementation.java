package ArraysAndArrayList;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysImplementation {

    public static void main(String[] args) {

        Scanner in =new Scanner(System.in);
/*        int[] arr = new int[4];
        for (int i = 0; i < arr.length; i++) {
            arr[i]= in.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    //for every element in the array, print the elements
        for (int num:arr
             ) {
            System.out.println(num);
        }

        System.out.println(Arrays.toString(arr));*/

        String[] str = new String[4];

        for (int i = 0; i < str.length; i++) {
            str[i]= in.next();
            //System.out.println(str[i]);
        }
        System.out.println(Arrays.toString(str));
    }
}
