class Solution {
    public long maximizeSum(int[] nums, int k) {

        long sum = 0;
        int n = nums.length;

        int[] gain = new int[n];

        for(int i = 0; i < n; i++) {

            sum += nums[i];

            char[] arr = String.valueOf(nums[i]).toCharArray();

            Arrays.sort(arr);

            String s = "";

            for(int j = arr.length - 1; j >= 0; j--) {
                s += arr[j];
            }

            int max = Integer.parseInt(s);

            gain[i] = max - nums[i];
        }

        Arrays.sort(gain);

        for(int i = n - 1; i >= n - k; i--) {
            sum += gain[i];
        }

        return sum;
    }
}