class Solution {
    private Map<Integer,List<Integer>> m;
    private Random r;
    public Solution(int[] nums) {
        m=new HashMap<>();
        r=new Random();
        for(int i=0;i<nums.length;i++){
            if(!m.containsKey(nums[i])) m.put(nums[i],new ArrayList<>());
            m.get(nums[i]).add(i);
        }
    }
    public int pick(int target) {
        List<Integer> indices=m.get(target);
        int randomIndex=r.nextInt(indices.size());
        return indices.get(randomIndex);
    }
}