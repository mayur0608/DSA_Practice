package Searching;

public class LinearSearching  {

    public static void main(String[] args) {

        int[] nums= {10,18,43,56,78,32,22};

        int target=3232;

       // int ans =linearSearch(nums,target);
        //System.out.println(ans);

        System.out.println(linearSearch2(nums,32));
    }

    //search the target and return the element
    static int linearSearch2(int[] arr, int target)
    {
        if(arr.length==0)
        {
            return Integer.MAX_VALUE;
        }
        //run a foor loop

        for (int element : arr) {
            if (element == target) {
                return element;
            }
        }
        return Integer.MAX_VALUE;
    }

    //search in the array:return the index if item is found else -1
    static int linearSearch(int[] arr, int target)
    {
        if(arr.length==0)
        {
            return -1;
        }
        //run a foor loop

        for (int index = 0; index < arr.length; index++) {
            int element=arr[index];
            if(element== target)
            {
                return index;
            }
        }
        return -1;
    }
}
