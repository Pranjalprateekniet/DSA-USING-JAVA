class Solution {
    public long appealSum(String s) {
        int[] last=new int[26];
        long cur=0;
        long ans=0;
        int n=s.length();
        for(int i=0;i<n;i++){
            int c=s.charAt(i)-'a';
            cur+=i+1-last[c];
            ans+=cur;
            last[c]=i+1;
        }
        return ans;
    }
}