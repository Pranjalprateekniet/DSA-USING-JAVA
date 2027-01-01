class Solution {
    public int mostFrequentEven(int[] arr) {
        int n=arr.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int max=0;
        int num=-1;
        for(int i=0;i<n;i++){
            if(arr[i]%2==0)
            {
                int freq=map.get(arr[i]);
                if(freq>max){
                    max=freq;
                    num=arr[i];
                }

                else if(freq==max)
                {
                    num=Math.min(num,arr[i]);
                }
            }
        }
        return num;
    }
}