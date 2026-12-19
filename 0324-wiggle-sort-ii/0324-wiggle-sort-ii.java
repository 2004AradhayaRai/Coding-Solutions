class Solution {
    public void wiggleSort(int[] nums) {
        int n=nums.length;
        int []tmp=nums.clone();
        Arrays.sort(tmp);
        int left=(n-1)/2;
        int right = n-1;
        for(int i=0;i<n;i++) {
            if(i%2==0) {
                nums[i]=tmp[left];
                left--;
            }
            else{
                nums[i]=tmp[right];
                right--;
            }
        }
    }
}