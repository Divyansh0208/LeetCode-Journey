class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] arr = new boolean[128][128];
        for (int i=0;i<128;i++) arr[i][i]=true;
        for (char[] i:mappings) arr[i[0]][i[1]]=true;
        for(int i=0;i+sub.length()<=s.length();i++) {
            boolean c=true;
            for(int j=0;j<sub.length(); j++) {
                if (!arr[sub.charAt(j)][s.charAt(i+j)]) {
                    c=false;
                    break;
                }
            }
            if(c) return true;
        }
        return false;
    }
}