class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);

        int first = nums[0];
        int last = nums[nums.length-1];
        int mid = nums[nums.length/2];

        if(first==mid){
            return first;
        }else if(mid==last){
            return last;
        }
        return mid;
    }
}