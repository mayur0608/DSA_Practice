package Searching;

public class SearchInRange {

    public static void main(String[] args) {

        int[] arr = {18,12,45,67,56,88,99,999};
        int target=45;

        System.out.println(linearSearchInRange(arr,56,1,3));
        System.out.println(linearSearchInRange2(arr,target,1,6));
    }

    static int linearSearchInRange2(int[] arr, int target, int start, int end) {
        if (arr.length < 1) {
            return -1;
        }
        for (int i = start; i <=end; i++) {
            int element=arr[i];
            if (element==target ) {
                return i;
            }
        }
        return -1;
    }


        static boolean linearSearchInRange(int[] arr, int target, int start, int end)
    {
        if(arr.length<1)
        {
            return false;
        }
        for (int i = start; i <end-1 ; i++) {

            if(target==arr[start])
            {
                return true;
            }


        }
        return false;
    }
}
