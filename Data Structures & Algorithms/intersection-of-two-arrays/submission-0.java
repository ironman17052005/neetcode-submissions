class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet <Integer> hash = new HashSet<>();
        HashSet <Integer> resultHash = new HashSet<>();
        int index = 0;
        for (int i = 0; i<nums1.length;i++){
            hash.add(nums1[i]);
        }
        for (int i = 0; i<nums2.length;i++){
            if(hash.contains(nums2[i])){
                resultHash.add(nums2[i]);
                hash.remove(nums2[i]);
            }


        }
        int [] arr = new int[resultHash.size()];
        int i = 0;
        for (int num: resultHash){
            arr[i++] = num;
        }

        return arr;





        
    }
}
/*
2:05 is when i start
the way i see this is to make this O(n) we will need a hashset, a hashmap will take a while and we dont need index, but idk if i can get a key from a hashset, well acutally i dont need too anyway, okay let do this
 it 2:16 and im having trouble with type conversion
*/