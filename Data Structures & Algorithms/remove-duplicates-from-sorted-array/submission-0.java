class Solution {
    public int removeDuplicates(int[] nums) {
        // Using two pointer approach
        int n= nums.length;
        int i=0;
        int j=1;
        int unique=1; // 1st element is always unique 
        while(j<n){
            if(nums[j]==nums[j-1]){
                // duplicate
                j++;
            }
            else{
                //unique
                nums[i+1]=nums[j];
                i++;
                j++;
                unique++;
            }
        }
        return unique;
    }
}