class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] arr=new int[n];
        for(int[] i:edges) arr[i[1]] |= 1<<i[0];
        int[] b=new int[1<<n];
        Arrays.fill(b, -1); 
        b[0]=0;
        for(int i=0;i<(1<<n);i++){
            if(b[i]<0) continue;
            int p=Integer.bitCount(i)+1;
            for(int j=0;j<n;j++){
                if((i>>j&1)==0 && (arr[j]&i)==arr[j]){
                    int nxt=i|1<<j;
                    b[nxt]=Math.max(b[nxt],b[i]+score[j]*p);
                }
            }
        }
        return b[(1<<n)-1];
    }
}