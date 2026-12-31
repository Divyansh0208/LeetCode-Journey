class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        boolean[] s=new boolean[1001];
        for(int i=0;i<nums1.length;i++) s[nums1[i]]=true;
        int t[]= new int[1001], c=0;
        for(int i=0;i<nums2.length;i++){
            if(s[nums2[i]]){
                t[c]=nums2[i];
                c++;
                s[nums2[i]]=false;
            }
        }
        int[] r=new int[c];
        for(int i=0;i<c;i++) r[i]=t[i];
        return r;
    }
}