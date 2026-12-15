class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0){
            return 0;
        }
        HashSet<Integer> nums_set = new HashSet<>();
    
        for(int num: nums){
            nums_set.add(num);
        }
        List<Integer> list = new ArrayList<>(nums_set);

        
        Collections.sort(list);
        int result = 1;
        int answer = 1;

        for(int i = 1; i < list.size(); i++){
            if (list.get(i-1) + 1 == list.get(i)){
                result += 1;
            } else{
                result = 1;
            }

            answer = Math.max(answer, result);
        }
        return answer;
    }
}
