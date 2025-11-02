package Searching;

public class Ceiling {

    public static void main(String[] args) {
        int [] arr={-8,-3,0,2,3,5,6,7,8,9};
        int [] arr1={-18,-12,-4,0,2,3,4,15,16,18,22,45,89};

        int[] arr2 = {2,3,5,9,14,16,18};
        int target=15;

        int ans= ceilingNumber(arr2, target);
        System.out.println(ans);
    }
//return the index of smallest number greater or equal to target
    static int ceilingNumber(int[] arr,  int target){
        //but what if target element is greater than the greatest number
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
        return start;
    }
}
