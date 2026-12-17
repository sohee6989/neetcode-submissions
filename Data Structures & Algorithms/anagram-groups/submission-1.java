class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> strMap = new HashMap<String, ArrayList<String>>();
        for(String str: strs){
            char[] chars = str.toCharArray();

            Arrays.sort(chars);
            String sorted = new String(chars);

            if(!strMap.containsKey(sorted)){
                strMap.put(sorted, new ArrayList<>());
            }
            strMap.get(sorted).add(str);
        }

        return new ArrayList<>(strMap.values());
    }
}


// String str = "bca";
// char[] chars = str.toCharArray();
// Arrays.sort(chars); // 오름차순
// String sorted = new String(chars); // "abc