class Solution {
    public int minDeletion(String s, int k) {
        int a=0;
        int[] arr=new int[26];
        for(char i:s.toCharArray()) arr[i-'a']++;
        Arrays.sort(arr);
        for(int i=0;i<26-k;i++) a+=arr[i];
        return a;
    }
}