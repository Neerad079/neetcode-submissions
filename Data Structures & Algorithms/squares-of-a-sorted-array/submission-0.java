class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] merge = new int[nums.length];
        int i=0;
        int j=nums.length-1;
        int k=nums.length-1;
        while(i<=j){
            int leftsq = nums[i]*nums[i];
            int rightsq = nums[j]*nums[j];
            if(leftsq<=rightsq){
                merge[k]=rightsq;
                k--;
                j--;
            }
            else if(rightsq<leftsq){
                merge[k]=leftsq;
                k--;
                i++;
            }
        }
        return merge;
    }
}