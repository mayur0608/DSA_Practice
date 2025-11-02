package Searching;

public class Floor {
    //return the index of smallest number lesser or equal to target
    public static void main(String[] args) {
        int [] arr={-8,-3,0,2,3,5,6,7,8,9};
        int [] arr1={-18,-12,-4,0,2,3,4,15,16,18,22,45,89};

        int[] arr2 = {2,3,5,9,14,16,18};
        int target=1;

        int ans= ceilingNumber(arr2, target);
        System.out.println(ans);
    }

    static int ceilingNumber(int[] arr,  int target){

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
        return end;
    }
}
