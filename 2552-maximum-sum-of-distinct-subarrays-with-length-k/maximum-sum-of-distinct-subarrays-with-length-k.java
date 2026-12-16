import java.util.*;

class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        int l = 0;
        int r = 0;

        long sum = 0;
        long maxSum = 0;

        HashSet<Integer> set = new HashSet<>();

        while (r < n) {

            while (set.contains(nums[r])) {
                set.remove(nums[l]);
                sum -= nums[l];
                l++;
            }

            set.add(nums[r]);
            sum += nums[r];

            if (r - l + 1 == k) {
                maxSum = Math.max(maxSum, sum);

                set.remove(nums[l]);
                sum -= nums[l];
                l++;
            }

            r++;
        }

        return maxSum;
    }
}