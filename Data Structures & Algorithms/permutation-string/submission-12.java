class Solution {
    public boolean checkInclusion(String s1, String s2) {
        boolean result = false;
        int s1Len = s1.length();
        HashMap<Character, Integer> s1Map = new HashMap<Character, Integer>();
        HashMap<Character, Integer> s2Map = new HashMap<Character, Integer>();

        for(char ch: s1.toCharArray()){
            s1Map.put(ch, s1Map.getOrDefault(ch, 0) + 1);
        }

        for(int i = 0; i < s2.length() - s1Len + 1; i++){
            String curLen = s2.substring(i, i + s1Len);

            for(char ch: curLen.toCharArray()){
                s2Map.put(ch, s2Map.getOrDefault(ch, 0) + 1);
            }

            if (s1Map.equals(s2Map)){
                return true;
            }
            s2Map.clear();
        }

        return result;
    }
}
