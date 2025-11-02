package Searching;

public class EvenDigits {

    public static void main(String[] args) {
        int[] arr = {12,4,6,777,8888};

        System.out.println(arr);
    }

    static int findNumbersInADigit(int[] nums){
        int count=0;
        for (int num:nums) {
            if(even(num))
            {
                count++;
            }

        }
        return count;
    }

    //function to check if number has even number of digits or not
     static boolean even(int num) {
        int numberOfDigits = digits(num);
        if(numberOfDigits%2 ==0)
        {
            return true;
        }
        return false;
    }

    static int digits(int num){
        int count =0;
        while(num>0){
            count++;
            num = num/10;
        }
        return count;
    }

}
