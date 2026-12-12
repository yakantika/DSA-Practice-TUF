class Solution {
    public List<Integer> leaders(int[] nums) {
        List<Integer> l = new ArrayList<>();
        int n = nums.length;
        l.add(nums[n-1]);
        int max = nums[n-1];

        for(int i=nums.length-2; i>=0; i--){
            if(nums[i] > max){
                l.add(nums[i]);
                max = nums[i];
            }
    
        }
        Collections.reverse(l);
        return l;
    }
}