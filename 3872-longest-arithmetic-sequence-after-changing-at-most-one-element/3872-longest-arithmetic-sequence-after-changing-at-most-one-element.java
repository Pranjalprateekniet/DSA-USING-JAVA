class Solution {
    public int longestArithmetic(int[] arr) {
        int n=arr.length;
        if(n<=2)
            return n;
        int res=2;
        int l=0;
        int r=2;
        long d=(long)arr[1]-arr[0];
        while(r<n){
            long d2=(long)arr[r]-arr[r-1];
            if(d2==d)
            {
                r++;
                continue;
            }
            if(r+1<n && (long)arr[r+1]-arr[r-1]==2*d)
            {
                int i=r+2;
                while(i<n && (long)arr[i]- arr[i-1]==d)
                    i++;
                res=Math.max(res,i-l);
                if(i>r+2){
                    l=r+1;
                    r=i;
                    continue;
                }
            }
            else if(l>1 && (long)arr[l]-arr[l-2]==2*d)
                res=Math.max(res,r-l+2);
            else
                res=Math.max(res,r-l+1);
            d=d2;
            l=r-1;
            r++;
            
        }
        if(l>1 && (long)arr[l]-arr[l-2]==2*d)
            res=Math.max(res,n-l+2);
        else
            res=Math.max(res,n-l+(l>0 ? 1:0));
        return res;
    }
}