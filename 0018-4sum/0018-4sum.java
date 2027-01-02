class Solution {
    public List<List<Integer>> fourSum(int[] arr, int target) {
        List<List<Integer>>ans=new ArrayList<>();
        int n=arr.length;
        Arrays.sort(arr);
        for(int i=0;i<n-3;i++){
            if(i>0 && arr[i-1]==arr[i])
                continue;
            for(int j=i+1;j<n-2;j++){
                if(j>i+1 && arr[j]==arr[j-1])
                    continue;
                int k=j+1;
                int l=n-1;
                while(k<l){
                    long sum=(long)arr[i]+arr[j]+arr[k]+arr[l];
                    if(sum<target){
                        k++;
                    }
                    else if(sum>target)
                        l--;
                    else{
                        List<Integer>list=new ArrayList<>();
                        list.add(arr[i]);
                        list.add(arr[j]);
                        list.add(arr[k]);
                        list.add(arr[l]);
                        ans.add(list);
                        k++;
                        l--;
                        while(k<l && arr[k]==arr[k-1])
                            k++;
                        while(k<l && arr[l]==arr[l+1])
                            l--;

                    }
                }
            }
        }
        return ans;
    }
}