class Solution {
    public int majorityElement(int[] nums) {
        int x = nums.length/2;
        HashMap<Integer, Integer> h = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            int n = nums[i];

            h.put(n,h.getOrDefault(n,0)+1);
        }

        for(Map.Entry<Integer, Integer> e: h.entrySet()){
            if(e.getValue() > x) return e.getKey();
        }
        return 0;
    }
}