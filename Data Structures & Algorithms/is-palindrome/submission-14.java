class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sorted_s = new StringBuilder();

        for(char ch: s.toCharArray()){
            if (Character.isLetterOrDigit(ch)) {
                sorted_s.append(Character.toLowerCase(ch));
            }
        }

        int l = 0;
        int r = sorted_s.length() -1;

        while(l < r){
            if (sorted_s.charAt(l) != sorted_s.charAt(r)){
                return false;
            }
            
            l++;
            r--;
        }
        return true;
    }
}
