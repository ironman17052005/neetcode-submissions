class Solution {
    public int lengthOfLongestSubstring(String s) {
        //it it 2:26 and im gonna start. so using this, i think we should use the first for loop to add this entire thing....wait let me see if i cna do this with 1 for loop,i could kinda use 2 nested for loop and it owuld't be o(n^2) because it doesnt transver the whole thing, so 2 solution, the problem is how do i claude ask me to use a hashset and not a hashmap so houlw do i know how to remove it front or something.......maybe im looking at this the wrong way........ claude told me to use l for front letter and r for new letter, hmmm so let take zxyzxyz for example, l would be z and and r would tranverse from z or x till z again......... everything time they add to hashset, and when it hit z.... then do l keep move to the right ohhhhh okay i think i got it, hash is there to check only, l and r is the one that determine the size and also r - l give the max count okay!!!
        


        int count = 0;
        int max = 0;
        int l = 0;
        int r = 0;
        HashSet <Character> hash = new HashSet<>();

        while (r < s.length()){
            //2 cases should be right, 1 is for check if it is then slide the left and the other is checkinf if the count is more than old One 

            while(hash.contains(s.charAt(r))){ // if the hash contain, l would move one while r stay the same, ysing kd exanoke, that would mean l mvoe one and r stay the same?, then should i make right to like y.... no that dont make sense, it best to make count --?
                hash.remove(s.charAt(l));
                l++;
                count--;
            }
            if(count > max){
                max = count;
            }



            count ++;
            hash.add(s.charAt(r));
            if(count > max){
                max = count;
            }
            r++;




        }
        return max;
    }
}
