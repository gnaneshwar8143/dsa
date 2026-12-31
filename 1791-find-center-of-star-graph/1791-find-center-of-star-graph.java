class Solution {
    public int findCenter(int[][] ma) {
        if(ma[0][0]==ma[1][0]||ma[0][0]==ma[1][1]){
            return ma[0][0];
        }
        else{
            return ma[0][1];
        }
        
    }
}