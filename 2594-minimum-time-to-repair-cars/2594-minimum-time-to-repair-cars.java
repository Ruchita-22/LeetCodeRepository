class Solution {
    public long repairCars(int[] ranks, int cars) {
        long min = 0, max = -1;
        long maxRank = 0;

        for(int rank : ranks) {
            maxRank = Math.max(maxRank, rank);
        }

        max = maxRank * 1L * cars * cars;

        long s = min, e = max;
        long ans = -1;
        while(s <= e) {
            long m = s + (e-s)/2;
            if(isPossible(ranks, m, cars)) {
                ans = m;
                e = m-1;
            } else {
                s = m+1;
            }
        }
        return ans;
    }
    // time = rank * n * n
    //time/rank ka squar = n
    private boolean isPossible(int[] nums, long m, int cars) {
        long count = 0;
        for(int num : nums) {
            count += Math.sqrt(m / num);
        }
        return count >= cars ? true : false;
    }
}