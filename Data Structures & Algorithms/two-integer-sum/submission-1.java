class Solution {
    public int[] twoSum(int[] nums, int target) {
        /* approach:
        * set to a map for Int. Int. 
+       * for each element subtract that much from the target
        * if whats left is in nums
        * return teh indices
        * initial constraint:
        * if length is 2 return 0 1
        */
        if(nums.length == 2){
            int[] ret = {0,1};
            return ret;
        }
        HashMap<Integer, Integer> checker = new HashMap<>();
        for(int i = 0; i< nums.length; i++){
            int needed = target - nums[i];
            if(checker.containsKey(needed)){
                return new int[]  {checker.get(needed), i};
            }
            checker.put(nums[i], i);
        }
        return null;
    }
}
