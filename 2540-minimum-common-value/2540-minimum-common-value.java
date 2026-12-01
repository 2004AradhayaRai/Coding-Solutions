class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        HashSet <Integer> set = new HashSet <>();
        List <Integer> list = new ArrayList <>();
        for(int i=0;i<nums1.length;i++) {
            set.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++){
            if(set.contains(nums2[i])) {
                list.add(nums2[i]);
                set.remove(nums2[i]);
            }
        }
        int min=Integer.MAX_VALUE;
        for(int i=0;i<list.size();i++) {
            min=Math.min(min,list.get(i));
        }
        if(list.isEmpty()) {
            return -1;
        }
        return min;
    }
}