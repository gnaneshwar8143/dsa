class Solution {
    public boolean lemonadeChange(int[] nums) {
        int f=0;
        int t=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==5){
                f+=1;
            }
            else if(nums[i]==10){
                if(f>0){
                    f-=1;
                    t+=1;
                }
                else{
                    return false;
                }
            }
            else{
                if(f>0&t>0){
                    f-=1;
                    t-=1;
                }
                else if(f>=3){
                    f-=3;
                }
                else{
                    return false;
                }
            }
        }
        return true;
        
    }
}