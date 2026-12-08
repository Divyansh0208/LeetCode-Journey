class Solution {
    public int minimumAverageDifference(int[] nums) {
        int res=-1;
        long post=0, pre=0, avg=Long.MAX_VALUE;
        for(int i:nums) post+=i;
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            pre+=num;
            post-=num;
            long tes;
            if(i<nums.length-1) tes=Math.abs((pre/(i+1))-(post/(nums.length-i-1)));
            else tes=pre/(i+1);
            if(tes<avg){
                avg=tes;
                res=i;
            }
        }
        return res;
    }
}