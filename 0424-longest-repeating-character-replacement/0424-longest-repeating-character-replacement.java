class Solution {
    public int characterReplacement(String s, int k) {
        int freq[] = new int[26];

        int i = 0, maxFreq = 0, len = 0;

        for(int j = 0; j < s.length(); j++) {
            char cj = s.charAt(j);
            freq[cj-'A']++;
            maxFreq = Math.max(maxFreq,freq[cj-'A']);

            while((j-i+1) - maxFreq > k) {
                char ci = s.charAt(i);
                freq[ci-'A']--;
                i++;
            }
            len = Math.max(len, j-i+1);
        }
        return len;
    }
}