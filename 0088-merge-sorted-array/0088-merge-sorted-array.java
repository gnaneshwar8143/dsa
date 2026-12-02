class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int ans[]=new int[m+n];
        int i=0;
        for(int j=0;j<m;j++){
            ans[i]=nums1[j];
            i++;
        }
        for(int k=0;k<n;k++){
            ans[i]=nums2[k];
            i++;
        }
        Arrays.sort(ans);
        int g=0;
        for(int h=0;h<ans.length;h++){
            nums1[g]=ans[h];
            g++;
        }
        
    }
}