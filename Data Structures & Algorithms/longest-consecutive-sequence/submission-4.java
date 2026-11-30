class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hash = new HashSet<>();

        int count = 0;
        int max = 0;
        int j = 1;
        for(int i = 0; i < nums.length;i++){
           hash.add(nums[i]) ;
        }

        for(int i = 0; i < nums.length; i++){
            if(!hash.contains(nums[i]-1)){
                                                j = 1;
                    count = 1;

                while(hash.contains(nums[i] + j)){
                    count++;
                    j++;
                    
                }
                if(count > max){
                        max = count;
                    }
            }

        }
        return max;
    }
}
