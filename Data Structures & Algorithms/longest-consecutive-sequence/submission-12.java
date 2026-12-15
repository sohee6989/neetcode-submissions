class Solution {
    public int longestConsecutive(int[] nums) {
        int answer = 0;
        HashSet<Integer> nums_set = new HashSet<>();
    
        for(int num: nums){
            nums_set.add(num);
        }
        
        for(int num: nums){
            if (!nums_set.contains(num-1)){
                int current = num;
                int length = 1;

                while(nums_set.contains(current+1)){
                    current++;
                    length ++;
                }
                answer = Math.max(answer, length);
            }
        }
        return answer;
    }
}
