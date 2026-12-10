class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> arr=new HashMap<>();
        for(int i=0;i<nums.length;i++) arr.put(nums[i],i);
        for(int[] i:operations){
            int a=i[0],b=i[1],c=arr.get(a);
            arr.remove(a);
            arr.put(b,c);
            nums[c]=b;
        }
        return nums;
    }
}