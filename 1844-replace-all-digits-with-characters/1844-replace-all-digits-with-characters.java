class Solution {
    public String replaceDigits(String s) {
        char[] arr=s.toCharArray();
        int n=arr.length;
        for(int i=1;i<n;i+=2){
            arr[i]=(char)(arr[i]+arr[i-1]-'0');
        }
        return new String(arr);
    }
}