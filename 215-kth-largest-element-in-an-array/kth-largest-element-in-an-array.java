class Solution {
    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        int target = n - k;
        int left = 0, right = n - 1;

        Random rand = new Random();

        while(left <= right) {
            int pivot = nums[left + rand.nextInt(right - left + 1)];

            int low = left;
            int mid = left;
            int high = right;

            while(mid <= high) {
                if(nums[mid] < pivot) {
                    int temp = nums[low];
                    nums[low] = nums[mid];
                    nums[mid] = temp;
                    low++;
                    mid++;
                }
                else if(nums[mid] > pivot) {
                    int temp = nums[high];
                    nums[high] = nums[mid];
                    nums[mid] = temp;
                    high--;
                }
                else {
                    mid++;
                }
            }

            if(target < low) {
                right = low - 1;
            }
            else if(target > high) {
                left = high + 1;
            }
            else {
                return pivot;
            }
        }

        return -1;
    }
}