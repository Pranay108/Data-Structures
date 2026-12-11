class Solution {
    public int minRange(int a, int b, int c) {
        int start = Math.min(Math.min(a,b),c);
        int end = Math.max(Math.max(a,b),c);
         int mini = 10000000;
        for(int i = start; i<=end; i++){
            if(a+b==i|| a+c==i || b+c==i){
                mini = Math.min(mini,i-start);
            } else{
                mini = Math.min(mini,end-start);
            }
        }
        return mini;
        
        
    }
}