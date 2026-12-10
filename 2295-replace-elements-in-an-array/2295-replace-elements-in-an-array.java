class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> arr=new HashMap<>();
        for (int i=0;i<nums.length;i++) arr.put(nums[i],i);
        for (int[] i:operations) {
            int a=arr.get(i[0]);
            nums[a]=i[1];
            arr.put(i[1],a);
        }
        return nums;
    }
}