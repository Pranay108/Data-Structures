class Solution {
    public int candyDistribution(int numAdults, int numChildren) {

        int ahead = numChildren + 1; // includes Bob
        int time = 0;

        while (true) {
            int childShare = 12 - Math.min(4, numAdults);
            if (ahead <= childShare) return time;

            ahead -= childShare;
            numAdults = Math.max(0, numAdults - 4);
            time += 5;
        }
  
    }

}