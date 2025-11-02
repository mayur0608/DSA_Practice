package Sorting;

import java.util.Arrays;

public class BubbleWrap {

    public static void main(String[] args) {
        int[] arr ={2,1,8,3,6,7};
        bub(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void bub(int[] arr){
        boolean swapped;
        for (int i = 0; i < arr.length-1; i++) {
            swapped=false;
            for (int j = 1; j <=arr.length-1-i; j++) {
                if(arr[j]<arr[j-1])
                {
                    int temp= arr[j];
                    arr[j]=arr[j-1];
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
