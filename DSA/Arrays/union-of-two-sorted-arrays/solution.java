class Solution {
    public int[] unionArray(int[] nums1, int[] nums2) {
        Set<Integer> s = new TreeSet<>();


        for(int i =0; i<nums1.length; i++){
            s.add(nums1[i]);
        }

        for(int i=0; i<nums2.length; i++){
            s.add(nums2[i]);
        }

        // return s.stream().mapToInt(Integer::intValue).toArray();

        int[] union = new int[s.size()];
        int ind = 0;
        for(int num: s){
            union[ind++] = num;
        }

        return union;
    }
}