class Solution {
    public int maxNumberOfBalloons(String text) {
        //without looking at the topic, hashmap is 100% invole, , it 1:31 btw, doesnt seem to inclide captital word so i can maybe use the 26 slot array, i can make an string ballon, then put then into an array, and everytime the while loop end that count everything in hash, okay so put it all in hash, then compare string ballon with hash, everytime the but how do i sovle duplicated...cause like if there 2 .....hmmm

        //no array, add text in hash, have a string ballong, everytime hash remove all string ballon, reduce value of hash, however there will be some left over, what is the good confistion and count condition damn,  maybe i have text / 7 and have while i < text / 7?

        int count = text.length()/7;
        int j = 0;
        int result = 0;
        HashMap<Character, Integer> hash = new HashMap <>();
        String ballon = "balloon";
        




        for(int i = 0; i < text.length();i++){
            if(hash.containsKey(text.charAt(i))){
                hash.put(text.charAt(i), hash.getOrDefault(text.charAt(i), 0)+1);
            } else{
                hash.put(text.charAt(i), 1);
            }
        }

        while (j<count){
                        int countInside = 0;

        for(int i = 0; i < ballon.length();i++){
            if(hash.getOrDefault(ballon.charAt(i), 0)>0){
                hash.put(ballon.charAt(i), hash.get(ballon.charAt(i))-1);

                countInside++;
            }

        }
        if(countInside == 7){
                    result++;
        }
        j++;
        }
        



        return result;
    }
}