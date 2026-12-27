class Solution {
    public int countSubarrays(int[] arr) {
        int n=arr.length;
        int right=0;
        int ans=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        while(right<n){
            if(map.containsKey(arr[right]))
                ans++;
            map.put(arr[right],right);
            right++;
        }
        return ans;
    }
}