class Solution {
    public boolean divisorGame(int n){
        if(n == 1) return false;
        return recursion(n, -1);
    }
    public boolean recursion(int n, int i){
        if(n == 1 && i == -1) return false;
        else if(n == 1 && i == 1) return true;
        i = -i;
        n = n - 1;
        return recursion(n, i);
    }
}