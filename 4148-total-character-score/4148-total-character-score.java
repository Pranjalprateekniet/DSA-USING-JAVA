class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n=word.length();
        int len=chars.length();
        int ans=0;
        for(int i=0;i<len;i++){
            int curr=limits[i];
            char target=chars.charAt(i);
            for(int j=0;j<n;j++){
                char ch=word.charAt(j);
                if(ch==target){
                    if(curr>0)
                    {
                        ans+=1;
                        curr--;
                    }
                }
            }
        }
        return ans;
    }
}