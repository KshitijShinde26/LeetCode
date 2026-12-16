class Solution {
    public int[] applyOperations(int[] nums) {
        int n = nums.length;
        int l = 0;

        // Step 1: Apply operations
        while(l < n - 1) {
            int r = l + 1;

            if(nums[l] == nums[r]) {
                nums[l] = nums[l] + nums[r];
                nums[r] = 0;
            }

            l++;
        }

        // Step 2: Move all zeros to the end
        int i = 0;

        for(int j = 0; j < n; j++) {
            if(nums[j] != 0) {
                nums[i] = nums[j];
                i++;
            }
        }

        // Fill remaining positions with zeros
        while(i < n) {
            nums[i] = 0;
            i++;
        }

        return nums;
    }
}