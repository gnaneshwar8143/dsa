class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                int count=map.get(arr[i]);
                map.put(arr[i],count+1);
            }
            else{
                map.put(arr[i],1);
            }
        }int count=0;
        String ans="";
        for(int j=0;j<arr.length;j++){
            if(map.get(arr[j])==1){
                count++;

            }
            if(map.get(arr[j])==1&&count==k){
               ans=arr[j];
            }
        }
        return ans;
        
    }
}