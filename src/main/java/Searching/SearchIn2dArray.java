package Searching;

import java.util.Arrays;

public class SearchIn2dArray {

    public static void main(String[] args) {
        int[][] arr= {
                {1,4,5},
                {2,6,8,9},
                {3,99,88}
        };
        int target = 9;
        int ans[]= search(arr,target);
        System.out.println(Arrays.toString(ans));
    }

     static int[] search(int[][] arr, int target) {



         for (int row = 0; row < arr.length; row++) {
             for (int col = 0; col < arr[row].length; col++) {
                 if(arr[row][col]==target)
                 {
                     return new int[]{row,col};
                 }
             }

         }
         return new int []{-1,-1};
    }
}
