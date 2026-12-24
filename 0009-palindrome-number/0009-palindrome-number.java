class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int num=x;
        int rem=0;
        while(num!=0){
            int digit=num%10;
            rem=rem*10+digit;
            num/=10;

        }
        return rem==x;
        
    }
}