class Solution {
    public int lengthOfLongestSubstring(String s) {
        int longestNum = 0;
        HashMap<Character, Integer> stringHash = new HashMap<>();

        // 시작 지점
        for (int i = 0; i < s.length(); i++){
            int curLen = 0;

            for(int j = i; j < s.length(); j++){
                char ch = s.charAt(j);
                
                if (stringHash.containsKey(ch)){
                    stringHash.clear();
                    break;
                } else {
                    stringHash.put(ch, 1);
                    curLen++;
                }
            }

            longestNum = Math.max(longestNum, curLen);
        }

        return longestNum;
    }
}
