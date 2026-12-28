class Solution {
    public int removeElement(int[] nums, int val) {
        Stack<Integer> s = new Stack<>();
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                s.push(nums[i]);
                k++;
            }
        }

        for (int i = 0; i < k; i++) {
            nums[i] = s.pop();
        }

        return k;
    }
}