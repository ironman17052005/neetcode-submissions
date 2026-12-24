class Solution {
    public boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length()-1;

        while(l<r){
            while((s.charAt(l) == ' ' || !Character.isLetterOrDigit(s.charAt(l))) && l < r){
                l++;
            }
            while((s.charAt(r) == ' ' || !Character.isLetterOrDigit(s.charAt(r))) && r > l){
                r--;
            }
        if( Character.toLowerCase( s.charAt(l)) != Character.toLowerCase( s.charAt(r))){
            return false;
        } else{
            l++;
            r--;
        }

        }
    return true;
        
    }
}
