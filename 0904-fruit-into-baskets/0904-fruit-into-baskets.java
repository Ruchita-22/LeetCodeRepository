class Solution { // k =2
    public int totalFruit(int[] nums) {
        return lengthOfTheLongestSubstringWithKUniqueCharactre(nums,2);
    }
    private int lengthOfTheLongestSubstringWithKUniqueCharactre(int nums[], int k) {
        Map<Integer,Integer> map = new HashMap<>();

        int i = 0, len = 0;

        for(int j = 0; j < nums.length; j++) {
            map.put(nums[j], map.getOrDefault(nums[j],0)+1);

            while(map.size() > k) {
                map.put(nums[i], map.get(nums[i])-1);
                if(map.get(nums[i]) == 0)   map.remove(nums[i]);
                i++;
            }
            len = Math.max(len,j-i+1);
        }
        return len;
    }
}