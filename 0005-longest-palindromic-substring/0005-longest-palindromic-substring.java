class Solution {
    public String longestPalindrome(String s) {
        if(s==null || s.length()<1)return "";
        int a=0,b=0;
        for(int i=0;i<s.length();i++){
            int l1=expandAroundCentre(s,i,i), l2=expandAroundCentre(s,i,i+1), l=Math.max(l1,l2);
            if(l>b-a){
                a=i-(l-1)/2;
                b=i+l/2;
            }
        }
        return s.substring(a,b+1);
    }
    private int expandAroundCentre(String s,int l,int r){
        while(l>=0 && r<s.length() && s.charAt(l) == s.charAt(r)){
            l --; r ++;
        }
        return r-l-1;
    }
}