class Solution {
    public long maxProduct(int[] nums) {
        int a=Integer.MIN_VALUE, b=Integer.MIN_VALUE;
        for(int i:nums){
            i=Math.abs(i);
            if(a<=i){
                b=a;
                a=i;
            }else if(b<i) b=i;
        }
        if(a*b>0) return(long) a*b*100000;
        else return (long)a*b*(-100000);
    }
}