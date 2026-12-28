class Solution {
    public int minLights(int[] lights) {
        int[] d=new int[lights.length+1];
        for(int i=0;i<lights.length;i++){
            int v=lights[i];
            if(v>0){
                d[Math.max(0,i-v)]++;
                d[Math.min(lights.length-1,i+v)+1]--;
            }
        }
        int c=0, ans=0;
        for(int i=0;i<lights.length;i++){
            c+=d[i];
            d[i]=c;
        }
        for(int i=0;i<lights.length;){
            if(d[i]==0){
                ans++;i+=3;
            }else i++;
        }
        return ans;
    }
}