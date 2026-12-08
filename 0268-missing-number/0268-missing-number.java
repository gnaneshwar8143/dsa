class Solution {
    public int missingNumber(int[] nums) {
        int i=0;
        while(i<nums.length){
            int c=nums[i];
            if(nums[i]<nums.length&&nums[i]!=nums[c]){
                swap(nums,i,c);
            }
            else{
                i++;
            }
        }
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=j){
                return j;
            }
        }
        return nums.length;

     
        
    }
       static void swap(int nums[],int start,int end){
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
        }
}