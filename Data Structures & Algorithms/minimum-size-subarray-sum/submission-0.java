  //okay it 4:17, this remind me of the buy low sell high so if a single array is higher than max sum then we would switch the l pointer to that one, the problem is that the length of the sub array matter  really more , let look at example 1
    // as l - r grow longer, 2 + 1 is 3, then we reach 5 which is higher than 5 so it so then we would switch to 5 and as 5 then 1 is 6 then 10 which is the max  so the out put is 3, but it can't be this simple,  there something i can't seem to see, like let say 5,1,5,5 and the atrget is 10, we pick 5, then 1 is 6, then 5 then we dont switch and it 11, then another 5 is not needed but we do need it to get the distance 2.....,  they also asked ask to use prefix sum and bianry search which i hae very little expierence with, with bianry search we could split but idk, prefix is............okay we porbalay need to do something with prefix, like claude said, it 4:28, been thinkg for over 10 minute, save this for now and go home, when i get home ill start the count but it been 10 minute, okay it  7:40; so like let make an prefix, 
//2,3,8,9,14,17 so the moment it hit 14, that mean it hit the target, so we remove the first which is 2 so that 12, another one make it 11, another one make it 6 so we stop, record this into that the max count is 5 to 5 is 5 is 11, best so far, move to the right one more make it 14 and remove l make it 9 so false. hm last step seem too wrong, maybe when we hit 14, okay let just fucking do the code
class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        //int[] prefix = new int[nums.length];
        int l = 0;
        int r = 0;
        int max = 0;
        int finalMax = 0;
        int count = 0;
        int finalCount = Integer.MAX_VALUE;
        boolean isZero = true;
        //i probaly only need 1 loop but im not that smart
        /*for(int i = 0; i < nums.length; i++){
            prefix[i] = prefix[i] + prefix[i+1];

        }*/ //nvm i dont need prefix now i think about it
    
        for( int i = 0; i < nums.length; i++){
            while(r < nums.length && max < target ){ // while max is less than target
                max = max + nums[r];// keep adding the prefix into max
                r++;//then move r pointer
                count++; //distance move up to till 

            }
            while(max >= target){//once the above loop is finished, chances are there maybe some int in the array we dont need so we start removing
                max = max - nums[l]; //remove the leftest array;
                l++; //move left so it shrink
                finalCount = Math.min(finalCount, count);
                isZero = false;

                count --; //moving left mean count shrink too to get the best result



            }
            //now i think it should be done, we do all we can, however we still need to like check answer cause  like each i should always each an answer, so we need to reset each count right? however count is right now bigger than finalcount and final count will always be 0 so how do i make it assign to count 1 time only?

            

       

            
        }
      
if(isZero ){
    return 0;
}else{
return finalCount ;

}







        
    }
}