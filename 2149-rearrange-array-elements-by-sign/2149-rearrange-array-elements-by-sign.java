class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int postivieInt []=new int [n/2];
        int negativeInt []=new int[n/2];

        int k=0;
        int j=0;

        for(int i=0;i<n;i++) {
            if(nums[i]>0) {
                postivieInt[k]=nums[i];
                k++;
            }
            else{
                negativeInt[j]=nums[i];
                j++;
            }
        }
        int m=0,a=0;
        for(int i=0;i<n;i++) {
            if(i%2==0) {
                nums[i]=postivieInt[m];
                m++;
            }
            else{
                nums[i]=negativeInt[a];
                a++;
            }
        }
        return nums;
    }
}