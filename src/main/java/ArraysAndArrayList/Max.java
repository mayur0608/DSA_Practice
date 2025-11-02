package ArraysAndArrayList;

public class Max {
    public static void main(String[] args) {

        int[] arr = {2, 4, 5, 6, 7};

        System.out.println(maxRange(arr, 1, 2));
    }

    static int maxRange(int[] arr, int start, int end) {


        if(end>start)
        {
            return -1;
        }

        if(arr==null){
            return -1;
        }
        if(arr.length==0){
            return -1;
        }
        int max = arr[start];
        for (int i = start; i <= end; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;

    }
}
