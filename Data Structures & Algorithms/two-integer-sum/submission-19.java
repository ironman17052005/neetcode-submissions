class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer, Integer> hash = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int temp = target - nums[i];

            if(hash.containsKey(temp)){
            int[] result = {hash.get(temp),i};

                return result;                
            } 
                                    hash.put(nums[i], i);

        }
            return new int[0];

    }
}
