class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int mx = 0;
        int cr = 0;

        for(int i=0; i<nums.length; i++){
            if(nums[i] == 1){
                cr++;
                if(cr>mx) mx = cr;
            }else{
                cr = 0;
            }
        }
        return mx;
    }
}