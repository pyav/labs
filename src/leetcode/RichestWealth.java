/**
 * https://leetcode.com/problems/richest-customer-wealth/description
 * 
 * Output:
 * ------
 * 17
 */

public class RichestWealth {
    public int maximumWealth(int[][] accounts) {
        int max = 0, sum = 0;

        for(int[] wealth : accounts) {
            sum = 0;
            for(int val : wealth) {
                sum += val;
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

