class Solution {
    
    public int splitArray(int[] nums, int k) {

        long min = 0, max = 0;

        for (int num : nums) {
            min = Math.max(min, num);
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

        long count = 1;
        long sum = 0;

        for (int num : nums) {

            if (sum + num <= m) {
                sum += num;
            } else {
                count++;
                sum = num;
            }
        }

        return count <= k;
    }

}