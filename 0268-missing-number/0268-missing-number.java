class Solution {
    public int missingNumber(int[] nums) {
        int sum=0;
        int actSum=0;
        for(int i=0;i<=nums.length;i++) {
            actSum += i; 
        }for(int i=0;i<nums.length;i++) {
            sum += nums[i];
        }
        return actSum - sum ;

    }
}