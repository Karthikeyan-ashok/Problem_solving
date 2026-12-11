class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i = 0, j = 0, k = 0;
        while(j<s.length() && k<t.length())
        {
            char c = t.charAt(k);
            if(s.charAt(j) == c)
            {
                j++;
            }
            j = Math.max(j,i+1);
            if(s.charAt(i) == c)
            {
                i++;
            }
            k++;
        }
        return j==s.length();
    }
}