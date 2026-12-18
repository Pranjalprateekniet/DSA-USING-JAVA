class Solution {
    public void sortColors(int[] arr) {
        int n=arr.length;
        int i=0;
        int k=n-1;
        int j=0;
        while(j<=k){
            if(arr[j]==0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j++;
            }
            else if(arr[j]==1)
                j++;
            else{
                int temp=arr[k];
                arr[k]=arr[j];
                arr[j]=temp;
                k--;
        }
        }
    }
}