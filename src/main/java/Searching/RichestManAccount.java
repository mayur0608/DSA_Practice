package Searching;

public class RichestManAccount {
    public static void main(String[] args) {

    }

    public static int maxWealth(int[][] accounts){
        int ans= Integer.MIN_VALUE;
        for (int person = 0; person < accounts.length; person++) {

            int rowSum=0;
            for (int account = 0; account < accounts[person].length; account++) {

            rowSum+=accounts[person][account];
            }
            //now we have sum of accounts of person

            if(rowSum>ans)
            {
                ans=rowSum;
            }
        }
        return ans;
    }
}
