class Solution {
    public boolean divisorGame(int n) {
        boolean[] a=new boolean[n+1];
        for(int i=2;i<=n;i++){
            for(int j=1;j<i;j++){
                if(i%j==0 && !a[i-j]){
                    a[i]=true;
                    break;
                }
            }
        }
        return a[n];
    }
}