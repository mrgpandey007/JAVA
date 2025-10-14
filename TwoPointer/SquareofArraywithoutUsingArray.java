class Solution {
    public int[] sortedSquares(int[] nums) {
        int len=nums.length;
        int count=0;
        for(int i=0;i<len;i++) {
            if(nums[i]<0) count++;
            nums[i]*=nums[i];
        }
        int left=0;
        int right=len-1;
        if(count==len) {
            for(int i=0;i<len/2;i++) {
                int temp=nums[i];
                nums[i]=nums[len-i-1];
                nums[len-i-1]=temp;
            }
            return nums;
        }
        while(count!=0) {
            if(nums[left]>nums[right]) {
                int temp=nums[left];
                nums[left]=nums[right];
                nums[right]=temp;
            }
            right--;
            if(left==right) {
                left++;
                right=len-1;
                count--;
            }
        }
        return nums;
    }
}