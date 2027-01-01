class Solution {
    public int maxProduct(int[] nums) {
        int max = nums[0];   // largest product ending here
        int min = nums[0];   // smallest product ending here
        int ans = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];

            // A negative number turns the largest into the smallest, and vice versa
            if (x < 0) {
                int temp = max;
                max = min;
                min = temp;
            }

            // Either extend the previous subarray or start fresh at x
            max = Math.max(x, max * x);
            min = Math.min(x, min * x);

            ans = Math.max(ans, max);
        }

        return ans;
    }
}