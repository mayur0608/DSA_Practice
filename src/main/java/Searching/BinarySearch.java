package Searching;

public class BinarySearch {

    public static void main(String[] args) {
        int [] arr={-8,-3,0,2,3,5,6,7,8,9};
        int target=-7;

        int ans= binary(arr, target);
        System.out.println(ans);
    }

    static int binary(int[] arr, int target){

        int start=0;
        int end=arr.length-1;

        while(start<=end)
        {
           int  mid = start+ (end-start)/2;

           if(target<arr[mid])
           {
               end=mid-1;
           } else if (target>arr[mid]) {

               start=mid+1;

           }
           else {

               return  mid;
           }
        }
        return -1;
    }
}
