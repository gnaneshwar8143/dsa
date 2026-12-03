class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
       HashMap<Integer,Integer>map=new HashMap<>();
       int n=nums.length/2;
       for(int i=0;i<nums.length;i++){
        
        if(map.containsKey(nums[i])){
            int count=map.get(nums[i]);
            map.put(nums[i],count+1);
        }
        else{
            map.put(nums[i],1);
        }
       }
       for(int num:map.keySet()){
        if(map.get(num)>n){
            return num;
        }
       }
       return nums[0];
        
    }
}