class Solution {
    public int firstMissingPositive(int[] arr) {
        Arrays.sort(arr);
        int target=1;
        for(int n :  arr){
            if(n>0 && n==target)
                target++;
            else if(n>target)
                return target;
            
        }
        return target;
    }
}