class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();

        for ( int i : nums){
            if(hs.contains(i)){
                return true;
            }
            hs.add(i);
        }

        return false;
    }
}



// intutition
    // O(n)

//edge case? 
    // emppty
    // 

// loop i = 0 -> n 
    // if nums[i] is duplicate
        // true
// return false 