/**
 * https://leetcode.com/problems/3sum-smaller/
 * 
 * Output:
 * ------
 * 2
 * 0
 * 0
 */

import java.util.Arrays;

public class ThreeSumSmaller {
    public int threeSumSmaller(int[] nums, int target) {
		Arrays.sort(nums);
        int count = 0;

		for (int i = 0; i < nums.length - 2; i++) {
            if (nums[i] + nums[i + 1] + nums[i + 2] >= target) {
                break;
            }
            int j = i + 1;
			int k = nums.length - 1;

			while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];

				if (sum >= target) {
					k--;
				} else {
                    count += k - j;
                    j++;
				}
			}
		}

		return count;
    }

    public static void main(String[] args) {
        System.out.println(new ThreeSumSmaller().threeSumSmaller(new int[]{-2,0,1,3}, 2));
        System.out.println(new ThreeSumSmaller().threeSumSmaller(new int[]{}, 0));
        System.out.println(new ThreeSumSmaller().threeSumSmaller(new int[]{0}, 0));
    }
}

