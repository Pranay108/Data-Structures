class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;
        int ans = 1;
       // prefix:
       int p = 1;
       int [] pre = new int [n];
       pre[0] = 1;
        for (int i = 1; i < n; i++) {
            if(nums[i-1] <= nums[i]) {
                p++;
                pre[i] = p;
            }
            else{
                p =1;
                pre[i] = p;

            }
        }
        // Suffix
        int s = 1;
        int[] suf = new int[n];

        suf[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {
                s++;
            } 
            else {
                s = 1;
            }

            suf[i] = s;
        }

         for (int i = 0; i < n; i++) {

    int left = 0;
    int right = 0;

    if (i > 0) {
        left = pre[i - 1];
    }

    if (i < n - 1) {
        right = suf[i + 1];
    }

    if (i > 0 && i < n - 1 &&
        nums[i - 1] <= nums[i + 1]) {

        ans = Math.max(ans, left + 1 + right);

    } else {

        ans = Math.max(ans, Math.max(left, right) + 1);
    }
}   
            

        return ans;
    }
}
