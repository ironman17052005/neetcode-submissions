class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hash = new HashMap<>();
        int result = 0;
        for(int i = 0; i < nums.length;i++){
             result = target - nums[i];
            if(hash.containsKey(result)){
                int[] index = {hash.get(result),i};
                return index;
            }
                hash.put(nums[i], i);

        }
        int[] nothing = {0};
        return nothing;
    }
}
