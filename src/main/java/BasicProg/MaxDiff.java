package BasicProg;

public class MaxDiff {

    public static void main(String[] args) {
        int arr[]={2, 3, 10, 6, 4, 8, 1};
        System.out.println(maxDifference(arr));
    }

    static int maxDifference(int[] arr)
    {int mydiff = arr[1]-arr[0];
        for (int i = 0; i <arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {

                if(arr[j]-arr[i]>mydiff)
                {
                    mydiff= arr[j]-arr[i];
                }
            }
        }
        return mydiff;
    }
}
