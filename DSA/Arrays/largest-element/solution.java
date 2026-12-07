class Solution {
    public int largestElement(int[] nums){
        int fm = nums[0];

        if(nums.length == 0) return nums[0];
        
        for(int i=1; i<nums.length; i++){
            int cm = nums[0];
            if(nums[i-1] < nums[i]) cm = nums[i];
            else cm = nums[i-1];
            fm= Math.max(fm, cm);
        }
        return fm;
    }
}