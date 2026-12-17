// class Solution2 {
//     public int lengthOfLongestSubstring(String s) {
//         int longestNum = 0;
//         HashMap<Character, Integer> stringHash = new HashMap<>();

//         // 시작 지점
//         for (int i = 0; i < s.length(); i++){
//             int curLen = 0;

//             for(int j = i; j < s.length(); j++){
//                 char ch = s.charAt(j);
                
//                 if (stringHash.containsKey(ch)){
//                     break;
//                 } else {
//                     stringHash.put(ch, 1);
//                     curLen++;
//                 }
//             }

//             longestNum = Math.max(longestNum, curLen);
//             stringHash.clear();
//         }

//         return longestNum;
//     }
// }

// 슬라이딩 윈도우 사용하기
class Solution{
    public int lengthOfLongestSubstring(String s) {
        int longestNum = 0;
        HashMap<Character, Integer> stringHash = new HashMap<>();
        int startIndex = 0;

        for (int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
                
            if (stringHash.containsKey(ch) && stringHash.get(ch) >= startIndex){
                startIndex = stringHash.get(ch) + 1;
            }

            stringHash.put(ch, i);
            longestNum = Math.max(longestNum, i - startIndex + 1);
        }
        return longestNum;
    }
}