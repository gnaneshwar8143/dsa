class Solution {
    public int[] singleNumber(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int count=0;
        for(int num:nums ){
            if(map.get(num)==1){
                count++;
            }
        }
        int ans[]=new int[count];
        int i=0;
        for(int num:nums){
            if(map.get(num)==1){
                ans[i]=num;
                i++;
            }
        }
        return ans;

        
    }
}