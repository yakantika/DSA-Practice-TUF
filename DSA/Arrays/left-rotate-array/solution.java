class Solution {
    public void rotateArray(int[] nums, int k) {
        
        int s = nums.length;
        if(s == 0) return;

        k = k % s;
        int[] temp = new int[k];

        for(int i=0; i<k; i++){
            temp[i] = nums[i];
        }

        int l=0;
        for(int j=k; j<nums.length; j++){
            nums[l] = nums[j];
            l++;
        }

        for(int i=0; i<k; i++){
            nums[s-k+i] = temp[i];
        }
         
    }
}