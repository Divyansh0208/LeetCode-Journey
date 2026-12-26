class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr=new boolean[101];
        for(int i:bulbs) arr[i]=!arr[i];
        List<Integer> a=new ArrayList<>();
        for(int i=1;i<101;i++){
            if(arr[i]) a.add(i);
        }
        return a;
    }
}