class Solution {
    public int mostFrequentEven(int[] nums) {
        Arrays.sort(nums);
        int count=0;
        for(int num:nums){
            if(num%2==0){
                count++;
            }
        }
        if(count==0){
            return -1;
        }
        int n[]=new int[count];
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                n[j]=nums[i];
                j++;
            }

        }
       int max=0;
       int ans=-1;
       int count1=1;
       for(int i=1;i<=n.length;i++){
        if(i<n.length&&n[i]==n[i-1]){
            count1++;
        }
        else{
            if(count1>max){
                max=count1;
                ans=n[i-1];
            }
            count1=1;
        }
       }
       return ans;

        
    }
}