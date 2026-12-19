class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int r=0;
        for(int i=0;i<words.length;i++){
            String word=words[i];
           
            for(int j=0;j<word.length();j++){
                if(r>=s.length()){
                    return false;
                }
                if(s.charAt(r)!=word.charAt(j)){
                    
                    
                   
                   return false;

                }
                r++;
                
               
            } if(r==s.length()){
                   return true;
                   }
        }
        return false;
    }
}