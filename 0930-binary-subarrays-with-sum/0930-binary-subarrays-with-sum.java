class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap <Integer,Integer> mp = new HashMap <>();
        int sum=0;
        int cnt=0;
        mp.put(0,1);
        for(int i=0;i<nums.length;i++) {
            sum=sum+nums[i];
            if(mp.containsKey(sum-goal)) {
                cnt = cnt + mp.get(sum-goal);
            }
            mp.put(sum,mp.getOrDefault(sum,0)+1);
        }
        return cnt;
    }
}