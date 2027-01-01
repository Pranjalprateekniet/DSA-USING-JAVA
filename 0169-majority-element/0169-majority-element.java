class Solution {
    public int majorityElement(int[] arr) {
        int n=arr.length;
        int k=n/2;
        int c=0;
        int ans=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]==ans)
                c++;
            else
                c--;
            if(c<0)
            {
                ans=arr[i];
                c=0;
            }
        }
        return ans;
    }
}