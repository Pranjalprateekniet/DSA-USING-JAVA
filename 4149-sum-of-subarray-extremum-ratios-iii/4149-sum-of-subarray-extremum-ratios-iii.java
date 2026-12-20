class Solution {
    public long extremumRatioSum(int[] arr) {
        int n=arr.length;
        long res=0;
        int c=0;
        for(int i=0;i<n;i++){
            if(i>0 && arr[i]==arr[i-1]){
                c++;
            }
            else
                c=1;
            res+=c;

        }
        return res;
    }
}