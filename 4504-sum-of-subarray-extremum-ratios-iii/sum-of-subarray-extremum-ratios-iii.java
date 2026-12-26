class Solution {
    public long extremumRatioSum(int[] arr) {
       long subCount = 1;
       long count = 0;
        for(int i = 1 ; i< arr.length;i++){
            if(arr[i-1]==arr[i]) subCount++;
            else{
                count += (subCount * (subCount+1))/2;
                subCount = 1;
            }
        }
        count += (subCount * (subCount+1))/2;
        return count;
    }
}