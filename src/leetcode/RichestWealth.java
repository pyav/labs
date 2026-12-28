/**
 * https://leetcode.com/problems/richest-customer-wealth/description
 * 
 * Output:
 * ------
 * 17
 */

public class RichestWealth {
    public int maximumWealth(int[][] accounts) {
        int max = 0;

        for (int i = 0; i < accounts.length; i++) {
            int sum = 0;
            for (int j = 0; j < accounts[0].length; j++) {
                sum += accounts[i][j];
            }
            max = Math.max(max, sum);
        }
        return max;
    }

    public static void main(String[] args) {
        int[][] accounts = {{2,8,7},{7,1,3},{1,9,5}};
        System.out.println(new RichestWealth().maximumWealth(accounts));
    }
}

