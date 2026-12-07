class Solution {
    public int minimumBuckets(String st) {

        int n=st.length();
        StringBuilder s=new StringBuilder(st);
        int count=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='.'|| s.charAt(i)=='B')
                continue;
            if(i-1>=0 && s.charAt(i-1)=='B')
                continue;
            if(i+1<n && s.charAt(i+1)=='.')
            {
                s.setCharAt(i+1,'B');
                count++;
            }
            else{
                if(i-1>=0 && s.charAt(i-1)=='.')
                    count++;
                else 
                    return -1;
            }
        }
        return count;
    }
}