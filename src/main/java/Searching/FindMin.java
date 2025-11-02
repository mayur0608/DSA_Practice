package Searching;

public class FindMin {

    public static void main(String[] args) {
        int[] arr ={4,1,5,6,-7,2};
        System.out.println(min(arr));
    }

    static int min(int[] arr)
    {
        if(arr.length<1)
        {
            return -1;
        }
        int minNum= arr[0];
        for (int index = 0; index <arr.length ; index++) {

            if(arr[index]<minNum)
            {
                minNum=arr[index];

            }

        }
        return minNum;
    }
}
