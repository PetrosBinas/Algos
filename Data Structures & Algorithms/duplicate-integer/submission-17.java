
class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> checkerSet = new HashSet<>();

        for (int i = 0; i < nums.length; i++){
            if (!checkerSet.add(nums[i])) return true;
        }
        return false;
    }
}