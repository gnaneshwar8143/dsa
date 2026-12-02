class Solution {
    public int maxProfit(int[]nums) {
        int min=nums[0];
        int max=0;
        for(int i=1;i<nums.length;i++){
            min=Math.min(min,nums[i]);
            int p=nums[i]-min;
            max=Math.max(max,p);
        }
        return max;
        
    }
}