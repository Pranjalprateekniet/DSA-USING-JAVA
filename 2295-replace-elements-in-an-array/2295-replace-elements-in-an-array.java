class Solution {
    public int[] arrayChange(int[] arr, int[][] op) {
        int n=arr.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(arr[i],i);
        }
        int len=op.length;
        for(int i=0;i<len;i++){
                int old=op[i][0];
                int newval=op[i][1];
                int key=map.get(old);
                arr[key]=newval;
                map.remove(old);
                map.put(newval,key);
        }
        return arr;
    }
}