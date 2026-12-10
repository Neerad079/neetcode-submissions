class Solution {
    static void swap(int[]a, int i, int j){
        int temp = a[i];
        a[i]=a[j];
        a[j]=temp;
    }
    public void sortColors(int[] nums) {

        int n = nums.length;
        int low=0;
        int mid=0;
        int high=n-1;
        while(mid<=high){
            if(nums[mid]==0){
                swap(nums,mid,low);
                low++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else{
                swap(nums,mid,high);
                high--;
            }
        }
        
    }
}