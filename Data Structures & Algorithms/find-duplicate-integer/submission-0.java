class Solution {
    public int findDuplicate(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int i:nums) {
            if (!numSet.contains(i)) {
                numSet.add(i);
            } else {
                return i;
            }
        }
        return -1;
    }
}
