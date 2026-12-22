class Solution {
    public int minDeletion(String s, int k) {
        int c[]=new int[26];
        for(char ch : s.toCharArray()){
            c[ch-'a']++;
        }
        Arrays.sort(c);
        return Arrays.stream(c,0,26-k).sum();
    }
}