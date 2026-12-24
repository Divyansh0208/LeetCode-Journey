class Solution {
    public int bulbSwitch(int n) {
        int a=0;
        long i=1;
        while(i*i<=n){
            a++;
            i++;
        }
        return a;
    }
}