class Solution {
    public boolean checkInclusion(String s1, String s2) {
        boolean result = false;
        int s1Len = s1.length();
        HashMap<Character, Integer> s1Map = new HashMap<Character, Integer>();
        HashMap<Character, Integer> s2Map = new HashMap<Character, Integer>();

        if (s1.length() > s2.length()) {
            return false;
        }

        for(char ch: s1.toCharArray()){
            s1Map.put(ch, s1Map.getOrDefault(ch, 0) + 1);
        }

        String curLen = s2.substring(0, 0 + s1Len);

        for(char ch: curLen.toCharArray()){
            s2Map.put(ch, s2Map.getOrDefault(ch, 0) + 1);
        }

        if (s1Map.equals(s2Map)){
           return true;
        }

        for(int i = 1; i < s2.length() - s1Len + 1; i++){
            char removeChar = s2.charAt(i - 1);
            char newChar = s2.charAt(i + s1Len - 1);

            s2Map.put(removeChar, s2Map.get(removeChar) - 1);
            if (s2Map.get(removeChar) == 0) {
    s2Map.remove(removeChar);
}
            s2Map.put(newChar, s2Map.getOrDefault(newChar, 0) + 1);

            if (s1Map.equals(s2Map)){
                return true;
            }
        }

        return result;
    }
}
