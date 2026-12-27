class Solution {
    public String reverseVowels(String s) {
        char [] c=s.toCharArray();
        int left=0;
        int right=c.length-1;
        while(left<right){
            if(!v(c[left])){
                left++;
            }
            if(!v(c[right])){
                right--;
            }
            if(v(c[left])&&v(c[right])){
                char temp=c[left];
                c[left]=c[right];
                c[right]=temp;
                left++;
                right--;

            }
        }
        return new String(c);
    }
    public boolean v(Character ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
            return true;
        }
        else{
           return false;
        }
    }
}