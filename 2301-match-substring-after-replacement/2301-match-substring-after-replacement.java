class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] arr = new boolean[128][128];
        for(char[] i : mappings){
            char x=i[0], y=i[1];
            arr[y][x]=true;
        }
        for(int i=0;i<=s.length()-sub.length();i++){
            boolean c=true;
            for(int j=0;j<sub.length();j++){
                char a=s.charAt(i+j), b=sub.charAt(j);
                if(a!=b && !arr[a][b]){
                    c=false;
                    break;
                }
            }
            if(c) return true;
        }
        return false;
    }
}