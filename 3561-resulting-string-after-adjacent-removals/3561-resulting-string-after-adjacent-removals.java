class Solution {
    public String resultingString(String s) {
        char[] arr=new char[s.length()];
        int b=0;
        for(char i:s.toCharArray()){
            if(b>0){
                char p=arr[b-1];
                if(Math.abs(i-p)==1 || Math.abs(i-p)==25){
                    b--;
                    continue;
                }
            }
            arr[b++]=i;
        }
        return new String(arr,0,b);
    }
}