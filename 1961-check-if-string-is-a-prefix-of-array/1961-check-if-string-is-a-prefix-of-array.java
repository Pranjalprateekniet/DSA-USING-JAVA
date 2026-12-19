class Solution {
    public boolean isPrefixString(String s, String[] arr) {
        StringBuilder sb=new StringBuilder();
        int n=arr.length;
        for(int i=0;i<n;i++){
            sb.append(arr[i]);
            if(sb.toString().equals(s))
                return true;
        }
        if(sb.toString().equals(s))
            return true;
        return false;
    }
}