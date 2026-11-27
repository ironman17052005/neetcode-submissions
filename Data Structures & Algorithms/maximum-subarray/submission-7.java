class Solution {
    public int maxSubArray(int[] nums) {
        int sum = nums[0];
        int max = nums[0]; //both -1

        

        for (int i = 1; i < nums.length; i++){
            sum += nums[i]; //sum now -3
             if (sum < nums[i]){ //sum is -3 which si smaller than -2
                sum = nums[i];//ugh
            }
            if(sum > max){// -3 > -2
                max = sum;//false 
            }
            
        }
        
        return max;
    }
}
/*
hey claude i start at 2:42 okay? my bad, anyway shit man these kind of stuff again, uhg

let look at exmaple 1, at first i was thinkg just focus on possitive number but i know for a fact some of these will have negattove number only, let see 
start at 2, plus -3 is -1, store it, then move to 4 which is 6, higher than -1 so store it,, since 4 is bigger than 2, switch the left pointer to 4 and right poister to -2 and keep moving till the right pointer get a higher numebr than left pointer , btw i forgot to mention im gonna use pointer, my bad


*/
