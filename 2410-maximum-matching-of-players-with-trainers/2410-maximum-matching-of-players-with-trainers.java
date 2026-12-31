class Solution {
    public int matchPlayersAndTrainers(int[] g, int[] s) {
         Arrays.sort(g);
        Arrays.sort(s);
        int l=0;
        int r=0;
        int count=0;
        while(r<s.length&&l<g.length){
            if(s[r]>=g[l]){
                l=l+1;
                count++;
            }
           
                r=r+1;
            
        }
        return count;
        
    }
}