class Solution {
    public int[] searchRange(int[] nums, int target) {
        int ans[] =new int[2];
        ans[0]=first(nums,target);
        ans[1]=second(nums,target);
        return ans;

        
    }
    private int first(int []nums,int f){
        int left=0;
        int right=nums.length-1;
        int res=-1;
        while(left<=right){
            int mid= left+(right-left)/2;
            if(nums[mid]==f){
                res=mid;
                right=mid-1;

            }
            else if(f>nums[mid]){
                left=mid+1;
            }
            else{
                right=mid-1;
            }

        }
        return res;
    }
        private int second(int []nums,int s){
        int left=0;
        int right=nums.length-1;
        int res=-1;
        while(left<=right){
            int mid= left+(right-left)/2;
            if(nums[mid]==s){
                res=mid;
                left=mid+1;

            }
            else if(s>nums[mid]){
                left=mid+1;
            }
            else{
                right=mid-1;
            }

        }
        return res;
    }
}