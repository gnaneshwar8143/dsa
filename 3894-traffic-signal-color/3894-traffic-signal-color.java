class Solution {
    public String trafficSignal(int timer) {
        String g="Green";
        String o="Orange";
        String r="Red";
        if(timer==0){
            return g;
        }
        else if(timer==30){
            return o;
        }
        else if(30<timer&&timer<=90){
            return r;

        }
        else{
            return "Invalid";
        }
        
    }
}