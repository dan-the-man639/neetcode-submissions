class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();


        for( int i = 0; i < nums.length; i++){
            if( hm.containsKey( nums[i] )){
             return new int[] { hm.get(nums[i]), i };
            }

            hm.put(complment(nums[i], target), i);
        }

        return new int[] {-1, -1};
    }

    public int complment(int current, int target){
        return target - current;
}

}
