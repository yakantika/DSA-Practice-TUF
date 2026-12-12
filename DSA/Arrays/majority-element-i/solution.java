class Solution {
    public int majorityElement(int[] nums) {
        int can = nums[0];
        int freq = 0;

        for(int num: nums){
            if(freq == 0) can = num;

            if(can == num) freq ++;
            else freq--;
        }
        return can;
    }
}