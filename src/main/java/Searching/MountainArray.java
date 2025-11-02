package Searching;

public class MountainArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,5,2,1};

        System.out.println(peakIndexInMountainArray(arr));

    }
    static int peakIndexInMountainArray(int[] arr)
    {
        int start=0;
        int end=arr.length-1;
        while(start<end)
        {
            int mid = start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                System.out.println("we are in the decreasing part of the array");
                //this may be the answer but look at the left too;
                end=mid;
                //this is why end!=mid-1
            }
            else {

                System.out.println("you are in the ascending part of the array");

                start=mid+1;//as mid+element is >mid element
            }
        }
        //in the end,start would be equal to end due to 2 checks done above
        //when start=end that would be the answer
        return start;
    }


}
