package Searching;

public class SearchInInfiniteArray {
    public static void main(String[] args) {
        int[] arr= {3,5,7,9,10,90,100,130,140,160,170};
        int target= 10;
        System.out.println(ans(arr,target));

    }
    static int ans(int[]arr ,int target) {
        //find the range first
        //first start with a box/range of 2
        int start = 0;
        int end = 1;
        //condition for the target to lie in the above range
        while (target > arr[end]) {
            int temp = end + 1;
            //for new end..we have to double the box
            //new end = oldend+size of box*2

            end = end + (end - start + 1) * 2;

            start = temp;
        }
        return InfiniteArray(arr, target, start, end);
    }
    static int InfiniteArray(int[] arr, int target,int start,int end)
    {

        while (start<=end)
        {

            int mid = start+ (end-start)/2;
            if(target<arr[mid]){
                end=mid-1;
            } else if (target>arr[mid]) {
                start=mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
}
