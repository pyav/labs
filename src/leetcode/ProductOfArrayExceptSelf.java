/**
 * https://leetcode.com/problems/product-of-array-except-self/
 *
 * Output:
 * ------
 * 24 12 8 6 
 * 0 0 9 0 0 
 */

public class ProductOfArrayExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        result[n-1] = 1;

        for (int i = n-2; i >= 0; i--) {
            result[i] = result[i+1] * nums[i+1];
        }

        int preMult = 1;

        for (int i = 0; i < n; i++) {
            result[i] *= preMult;
            preMult *= nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        int[] result = new ProductOfArrayExceptSelf().productExceptSelf(nums);
        for (int i : result) {
            System.out.printf("%d ", i);
        }
        System.out.println();
        int[] nums2 = {-1,1,0,-3,3};
        int[] result2 = new ProductOfArrayExceptSelf().productExceptSelf(nums2);
        for (int i : result2) {
            System.out.printf("%d ", i);
        }
        System.out.println();
    }

}

