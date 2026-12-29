class Solution {
    public int longestPalindrome(String s) {
        //okay it 3:39, feel like i barely did anything today, ugh 
        int max = 0;
        HashSet <Character> count = new HashSet<>();
        for(int i = 0; i < s.length(); i++){
            if(count.contains(s.charAt(i))){
                count.remove(s.charAt(i));
            max +=2;
            } else{
                count.add(s.charAt(i));
            }
        }
//now i need to make case
//case: 1 there 1 middle so abccccdd, it max 6 at the end with 2 extra so s.len - 1 = max + 1?
//case 2: no middle so let say for aabb; so count is empty so it should be good for just return max
//case 3 there 5 left over and we still just need max + 1 so i think i got that cover
        if(!count.isEmpty()){//if not empty mean there spare, rather it 1 spare or 100 spare we only need to plus 1 and ignore the rest
            return max + 1;
        } else {
            return max;//if none then return max
        } 





        
        




    }
}