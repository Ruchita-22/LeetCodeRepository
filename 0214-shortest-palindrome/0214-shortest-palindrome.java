class Solution {
    
    public String shortestPalindrome(String t) {
        String revT = new StringBuilder(t).reverse().toString();
        String s = t + "$" + revT;
        int z[] = getZarr(s);
        //System.out.println(Arrays.stream(z).boxed().collect(Collectors.toList()));
        int ans = 0;
        for(int i = 0; i < s.length(); i++) {
            if(i+z[i] == s.length()) {
                ans = Math.max(ans, z[i]);
            }
        }
        int longestSuffix = ans;
        String s1 = t.substring(ans);
        return new StringBuilder(s1).reverse().toString() + t ;
        
    }
    private int[] getZarr(String s) {
        int z[] = new int[s.length()];

        int l = 0, r = 0;
        for(int i = 1; i < s.length(); i++) {
            if(i <= r) {
                z[i] = Math.min(z[i-l], r-i+1);
            }
            while(i+z[i] < s.length() && s.charAt(z[i]) == s.charAt(i+z[i])) {
                z[i]++;
            }
            if(r < i+z[i]-1) {
                l = i;
                r = i+z[i]-1;
            }
        }
        return z;
    }
}