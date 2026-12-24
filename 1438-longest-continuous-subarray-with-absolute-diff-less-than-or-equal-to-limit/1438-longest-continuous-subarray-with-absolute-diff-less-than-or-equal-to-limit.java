class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> q1 = new ArrayDeque<>();
        Deque<Integer> q2 = new ArrayDeque<>();
        
        List<Integer> list = new ArrayList<>();

        int i = 0, len = 0;

        for(int j = 0; j < nums.length; j++) {
            while(q1.size() > 0 && q1.peekLast() < nums[j]) {
                q1.pollLast();
            }
            q1.addLast(nums[j]);

            while(q2.size() > 0 && q2.peekLast() > nums[j]) {
                q2.pollLast();
            }
            q2.addLast(nums[j]);

            while(q1.peekFirst() - q2.peekFirst() > limit) {
                if(q1.peekFirst() == nums[i]) {
                    q1.pollFirst();
                }
                if(q2.peekFirst() == nums[i]) {
                    q2.pollFirst();
                }
                i++;
            }
            len = Math.max(len,j-i+1);

        }
        return len;
    }
    
}