class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap <Integer,Integer> mp1 = new HashMap <>();
        HashMap <Integer,Integer> mp2 = new HashMap <>();

        for(int i=0;i<nums1.length;i++) {
            mp1.put(nums1[i],mp1.getOrDefault(nums1[i],0)+1);
        }
        for(int i=0;i<nums2.length;i++) {
            mp2.put(nums2[i],mp2.getOrDefault(nums2[i],0)+1);
        }
        ArrayList <Integer> list = new ArrayList<>();
        for(int key:mp1.keySet()) {
            if(mp2.containsKey(key)) {
                int min= Math.min(mp1.get(key),mp2.get(key));

                for(int i=0;i<min;i++) {
                    list.add(key);
                }
            }
            
        }

        int arr[] = new int [list.size()];
        for(int i=0;i<arr.length;i++) {
            arr[i]=list.get(i);
        }
        return arr;

    }
}