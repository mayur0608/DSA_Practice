package Sorting;

import java.util.Arrays;

public class SelectionSort {

    public static void main(String[] args) {

        int[] arr= {4,2,1,-3,-99};

        selection(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void selection(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            //find the max element in the remaining array and swap with the correct index
            int last=arr.length-1-i;
            int maxIndex= getMaxIndex(arr,0,last);
            swap(arr,maxIndex,last);
        }
    }
        static void swap(int[] arr,int first, int second){

        int temp= arr[first];
        arr[first]= arr[second];
        arr[second]=temp;
        }
    private static int getMaxIndex(int[] arr, int start, int last) {

        int max= start;
        for (int j = start; j <= last; j++) {
            if(arr[max]<arr[j])
            {
                max=j;
            }
        }
        return max;
    }
}
