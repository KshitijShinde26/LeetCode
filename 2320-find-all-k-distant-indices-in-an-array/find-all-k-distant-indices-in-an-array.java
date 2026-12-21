class Solution {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == key) {
                int j = Math.max(0, i - k);
                int end = Math.min(nums.length - 1, i + k);

                while (j <= end) {
                    set.add(j);
                    j++;
                }
            }
        }
        return new ArrayList<>(set);
    }
}