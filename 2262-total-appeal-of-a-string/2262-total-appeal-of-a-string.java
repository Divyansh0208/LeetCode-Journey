class Solution {
    public long appealSum(String s) {
        int[] arr=new int[26];
        Arrays.fill(arr,-1);
        long a=0,b=0;
        for (int i=0;i<s.length();i++) {
            int c=s.charAt(i)-'a';
            a+=i-arr[c];
            b+=a;
            arr[c]=i;
        }
        return b;
    }
}