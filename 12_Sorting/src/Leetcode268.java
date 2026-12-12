//https://leetcode.com/problems/missing-number/description/
class Leetcode268 {
    public void main(String[] args) {
        int[] nums = {3, 0, 1};
        int num = missingNumber(nums);
        System.out.println(num);
    }

    public int missingNumber(int[] nums) {
        int i = 0;
        while(i < nums.length) {
            int correct = nums[i];
            if(nums[i] < nums.length && nums[i] != nums[nums[i]]) {
                int temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }else i++;


        }
        for(int index = 0; index<nums.length; index++){
            if(nums[index] != index) {
                return index;
            }
        }
        return nums.length;
    }
}