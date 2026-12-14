class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> num_map = new HashMap<>();
        int[] result = new int[k];

        for(int num: nums){
            num_map.put(num, num_map.getOrDefault(num, 0) + 1);
        }

        int[][] result_map = new int[num_map.size()][2];
        int i = 0;
        for(Map.Entry<Integer, Integer> entry: num_map.entrySet()){
            result_map[i][0] = entry.getKey();
            result_map[i++][1] = entry.getValue();
        }

        Arrays.sort(result_map, (a,b) -> Integer.compare(b[1], a[1]));

        for(int j = 0; j < k; j++){
            result[j] = result_map[j][0];
        }

        return result;
    }
}
