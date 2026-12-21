class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap <String,List<String>> hash = new HashMap<>();
         List<List<List<String>>> result = new ArrayList<>();


    for(int i = 0; i < strs.length; i++){
        char[] chars = strs[i].toCharArray();
        Arrays.sort(chars);
        String sorted = new String(chars);
        if(!hash.containsKey(sorted)){
hash.put( sorted,new ArrayList<>());
        }
        hash.get(sorted).add(strs[i]) ;       
    }

    
    
    return new ArrayList<>(hash.values());
        
    }
}
