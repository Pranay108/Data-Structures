class Solution {
    public int candyDistribution(int numAdults, int numChildren) {

        int bob = numChildren + 1;  // line me Bob ka number
        int time = 0;

        while (true) {
            int candy;

            if (numAdults >= 4) {
                candy = 8;                // bachchon ka normal share
                numAdults -= 4;
            } else {
                candy = 12 - numAdults;   // bachi hui bhi bachchon ko
                numAdults = 0;
            }

            if (bob <= candy) {
                return time;              // Bob ko candy mil gayi
            }

            bob -= candy;                 // Bob line me aage aa gaya
            time += 5;                    // agla bag
        }
    }
}
    