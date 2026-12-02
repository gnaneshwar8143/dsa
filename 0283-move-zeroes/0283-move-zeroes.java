class Solution {
    public void moveZeroes(int[] nums) {
        int i=0;
        int c=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=0){
                nums[i]=nums[j];
                i++;
                c++;
            }
        }
        
        while(c!=nums.length){
            nums[c]=0;
            c++;

        }
        
    }
}