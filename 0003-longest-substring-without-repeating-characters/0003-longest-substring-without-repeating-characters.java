class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int i = 0, len  = 0;

        for(int j = 0; j < s.length(); j++) {
            char cj = s.charAt(j);

            while(set.contains(cj)) {
                char ci = s.charAt(i);
                set.remove(ci);
                i++;
            }
            set.add(cj);
            len = Math.max(len,set.size());
        }
        return len;
        
    }
}