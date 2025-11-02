package Sorting;

import java.util.Arrays;

public class BubblePractice {

    public static void main(String[] args) {
        int[] arr= {3,1,5,7,2,8};
        sortIn(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void sortIn(int[] arr)
    { boolean swapped;
        for (int i = 0; i < arr.length-1; i++) {
                swapped=false;
            for (int j = 1 ; j < arr.length-1-i; j++) {

                if(arr[j]<arr[j-1]){
                    //swap

                    int temp= arr[j];
                    arr[j]= arr[j-1];
                    arr[j-1]=temp;

                    swapped=true;
                }
            }
            if(!swapped)
            {
                break;
            }
        }
    }
}
