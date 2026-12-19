class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String st="";
        for(int i=0;i<words.length;i++){
            st+=words[i];
            if(st.equals(s)) return true;
            if(st.length()>st.length()) return false;
        }
        return false;
    }
}