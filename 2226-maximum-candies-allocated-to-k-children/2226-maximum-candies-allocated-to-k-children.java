class Solution {
    public int maximumCandies(int[] candies, long k) {
        long min = 1,  max = -1;
        long sum = 0;
        for(int candie : candies) {
            max = Math.max(max, candie);
            sum += candie;
        }
        long ans = 0;
        long s = min, e = max;
        while(s <= e) {
            long m = s + (e-s)/2;

            if(isPossible(candies, m, k)) {
                ans = m;
                s = m+1;
            } else {
                e = m-1;
            }
        }
        return (int)ans;
        
    }

    private boolean isPossible(int[] nums, long m, long k) {
        long count = 0;

        for(int num : nums) {
            count += num/m;
        }
        return count >= k ? true : false;
    }
}