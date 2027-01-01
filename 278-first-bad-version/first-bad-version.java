/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int mid = 0;
        int l = 1;
        int r = n;
        int ans=0;
        while(r>l){
            mid = l+((r-l)/2);
             if(isBadVersion(mid)) r = mid;
             else l = mid+1;
        }
        return r;
    }
}