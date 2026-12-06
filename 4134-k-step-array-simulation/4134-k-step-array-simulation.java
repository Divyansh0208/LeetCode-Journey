class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] a=Arrays.copyOf(nums,nums.length);
        while(k-->0){
            nums=Arrays.copyOf(a,nums.length);
            for(int i=0;i<nums.length;i++){
                a[i]=nums[i];
                if(i>0 && nums[i]>nums[i-1]) a[i]++;
                if(i<nums.length-1 && nums[i+1]>=nums[i]) a[i]--;
            }
        }
        return a;
    }
}