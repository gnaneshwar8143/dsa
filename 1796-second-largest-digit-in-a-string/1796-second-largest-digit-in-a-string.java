class Solution {
    public int secondHighest(String se) {
        int f=-1;
        int s=-1;
        for(int i=0;i<se.length();i++){
            char ch=se.charAt(i);
            if(ch>='0'&&ch<='9'){
                int d=ch-'0';
                if(d>f){
                    s=f;
                    f=d;
                }
                else if(d>s&&d<f){
                    s=d;
                }
            }
        }
        return s;
    }
}