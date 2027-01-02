class Solution {
    public int minEatingSpeed(int[] nums, int k) {
        
        long min = 1, max = 0;

        for (int num : nums) {
            max += num;
        }

        long s = min, e = max;
        long ans = -1;

        while (s <= e) {

            long m = s + (e - s) / 2;

            if (isPossible(nums, m, k)) {
                ans = m;
                e = m - 1;
            } else {
                s = m + 1;
            }
        }

        return (int) ans;
    }

    private boolean isPossible(int[] nums, long m, int k) {

        long count = 0;
        
        for (int num : nums) {
            count +=  Math.ceil((double)num/m);
            
        }

        return count <= k ? true : false;
    }

}