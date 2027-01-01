class Solution {
    public void sortColors(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        
        int index = 0;
        
        while(index <= right){
            if(nums[index] == 0){
                int temp = nums[index];
                nums[index] = nums[left];
                nums[left] = temp;
                left++;
                index++;
            } else if(nums[index] == 1){
                index++;
            } else {
                int temp = nums[index];
                nums[index] = nums[right];
                nums[right] = temp;
                right--;
            }
        }
    }
}