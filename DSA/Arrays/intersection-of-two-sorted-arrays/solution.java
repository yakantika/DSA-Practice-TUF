class Solution {
    public int[] intersectionArray(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;

        List<Integer> l = new ArrayList<>();

        int i = 0;
        int j =0;

        while(i<n && j<m){
            if(nums1[i] < nums2[j]){
                i++;
            }else if (nums2[j] < nums1[i]){
                j++;
            }
            else{
                l.add(nums1[i]);
                i++;
                j++;
            }
        }

            int[] ans = new int[l.size()];
            for (int k = 0; k < l.size(); k++) {
                ans[k] = l.get(k);
            }

            return ans;
        }
        
 

}