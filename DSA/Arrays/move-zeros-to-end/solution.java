import java.util.*;

class Solution {
    // Function to move zeroes to the end
    public void moveZeroes(int[] nums) {
        int j = 0;

        for(int i=0; i<nums.length; i++){
            if(nums[i] != 0) {
                int t = nums[j];
                nums[j] = nums[i];
                nums[i] = t;
                j++;
            }
        }

    }
}