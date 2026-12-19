class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int ans[]=new int[nums.length];
        int i=0;
        int j=1;
        for(int x:nums){
            if(x%2==0){
                ans[i]=x;
                i=i+2;

            }
            else{
                ans[j]=x;
                j=j+2;
            }
        }
        return ans;
        
    }
}