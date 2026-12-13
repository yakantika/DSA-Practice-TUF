class Solution {
    public void rotateArrayByOne(int[] nums) {
        int n = nums.length;
        int a = nums[0];

        for(int i=0;i<nums.length-1;i++){
            nums[i] = nums[i+1];
        }
        nums[n-1] = a;
    }
}