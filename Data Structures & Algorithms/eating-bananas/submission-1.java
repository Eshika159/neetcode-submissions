class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0; 
        for(int pile : piles) {
            high = Math.max(high, pile);
        }
        int res = high;
        while(low <= high){
            int k = (low+high) / 2;
            long hr = 0;
            for( int pile : piles) {
                hr += Math.ceil((double) pile/k);
            }
            if(hr <= h){
                res = Math.min(res, k);
                high = k - 1; //find smaller k
            } else {
                low = k + 1;
            }
        }
        return res;

    }
}
