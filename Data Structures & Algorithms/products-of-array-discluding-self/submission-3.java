class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] l = new int[nums.length];
        int[] r = new int[nums.length];
        int[] result = new int[nums.length];
        
         l[0] = 1;
         l[1] = nums[0];
        for(int i = 2; i < nums.length; i++){
            l[i] = nums[i-1] * l[i-1];
        }

        r[nums.length - 1] = 1;
        r[nums.length - 2] = nums[nums.length -1];
        for(int j = nums.length - 3; j >= 0; j--){
            r[j] = nums[j+1] * r[j+1];
        }

        for (int k = 0; k < nums.length; k++){
            result[k] = l[k] * r[k];
        }

        return result;
    }
}  
