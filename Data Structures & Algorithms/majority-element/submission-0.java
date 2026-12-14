class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> hash = new HashMap<>(); //im gonna save the count on the key and the int for the value, idk if i can replace the int key in hash without create duplicate so im proabaly gonna remove and add again with a i+1 int
        int total = 0;
        for(int i = 0; i < nums.length; i++){
            if(hash.containsKey(nums[i])){
                hash.put(nums[i], hash.get(nums[i])+1);
                
            } else{
                hash.put(nums[i], 1);
            }
            if(hash.get(nums[i])>( nums.length/2)){
                 total = nums[i];
            }

        }
       
return total;
    }
}