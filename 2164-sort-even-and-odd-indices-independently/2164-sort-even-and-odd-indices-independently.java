class Solution {
    public int[] sortEvenOdd(int[] nums) {
        List<Integer>list=new ArrayList<>();
        List<Integer>L=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                list.add(nums[i]);

            }
            else{
                L.add(nums[i]);
            }
        }
           
       Collections.sort(list);
       L.sort(Collections.reverseOrder());
       
         int e = 0, o = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                nums[i] = list.get(e++);
            } else {
                nums[i] = L.get(o++);
            }
        }
        return nums;
    }
}