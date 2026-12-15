class Solution {
    public boolean isPalindrome(String s) {
        String s_lower = s.toLowerCase();
        s_lower = s_lower.replaceAll("[^a-z0-9]", "");

        for(int i = 0; i < s_lower.length() / 2; i++){
            if (s_lower.charAt(i) != s_lower.charAt(s_lower.length() - (i + 1))){
                return false;
            }
        }

        return true;
    }
}
