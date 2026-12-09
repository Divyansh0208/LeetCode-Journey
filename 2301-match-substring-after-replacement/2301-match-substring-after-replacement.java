class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] arr=new boolean[128][128];
        for(char[] i: mappings) arr[i[0]][i[1]]=true;
        for(int i=0;i+sub.length()<=s.length();i++) {
            int j=0;
            while(j<sub.length()) {
                char a=sub.charAt(j), b=s.charAt(i + j);
                if (a!=b && !arr[a][b]) break;
                j++;
            }
            if(j==sub.length()) return true;
        }
        return false;
    }
}