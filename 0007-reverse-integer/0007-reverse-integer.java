class Solution {
    public int reverse(int x) {
        int n=x;
        int r=0;
        while(n!=0){
            int d=n%10;
            if(r>Integer.MAX_VALUE/10||r<Integer.MIN_VALUE/10){
                return 0;
            }
            r=r*10+d;
            n/=10;

        }
        return r;
        
    }
}