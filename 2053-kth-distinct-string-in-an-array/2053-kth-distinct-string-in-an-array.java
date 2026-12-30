class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> m=new HashMap<>();
        for(String i:arr) m.put(i,m.getOrDefault(i,0)+1);
        for(String i:arr){
            if(m.get(i)==1){
                k--;
                if(k==0) return i;
            }
        }
        return "";
    }
}