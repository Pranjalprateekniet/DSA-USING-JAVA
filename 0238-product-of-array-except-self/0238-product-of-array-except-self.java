class Solution {
    public int[] productExceptSelf(int[] arr) {
        int n=arr.length;
        int pre[]=new int[n];
        int suf[]=new int[n];
        int pro1=1;
        int pro2=1;
        for(int i=0;i<=n-1;i++){
            if(i==0)
                pre[i]=pro1;
            else
                pro1=pro1*arr[i-1];
            pre[i]=pro1;
        }
        for(int i=n-1;i>=0;i--){
            if(i==n-1)
                suf[i]=pro2;
            else
                pro2=pro2*arr[i+1];

            suf[i]=pro2;
        }
        for(int i=0;i<n;i++)
            pre[i]=pre[i]*suf[i];
        return pre;
    }
}