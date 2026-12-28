class Solution {
    public int minLights(int[] arr) {
        int n=arr.length;
        int diff[]=new int[n+1];
        boolean[] visible=new boolean[n];
        for(int i=0;i<n;i++){
            int v=arr[i];
            if(v!=0){
                int start=Math.max(0,i-v);
                int end=Math.min(n-1,i+v);
               diff[start]++;

                if (end + 1 < n) {
                    diff[end + 1]--;
                }
        }
        }
        int coverage=0;
        for(int i=0;i<n;i++){
            coverage+=diff[i];
            if (coverage > 0) {
                visible[i] = true;
            }
        }
        int i=0;
        int ans=0;
        while(i<n){
            if(visible[i]){
                i++;
                continue;
            }
            int len=0;
        while (i < n && !visible[i]) {
            len++;
            i++;
    }
            ans+=(len+2)/3;
    }
        return ans;
    }
}