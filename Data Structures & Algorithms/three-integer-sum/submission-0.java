class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> l1 = new ArrayList<>();
        Arrays.sort(nums); // array must be sorted first
        int n = nums.length;
        for(int i=0; i<n-2; i++){
            int left=i+1;
            int right=n-1;
            if(i>0 && nums[i]==nums[i-1]){ // if the previous ith element is the same as the current one , then skip that i
                continue;
            }
            while(left<right){
                int sum=nums[left]+nums[right];
                if(sum==-nums[i]){
                    // add it in the list
                    l1.add(List.of(nums[i],nums[left],nums[right]));
                    left++;
                    right--; 
                    while(left<n && nums[left]==nums[left-1]){// checking duplicates
                        left++;
                    }
                    while(right>=0 && nums[right]==nums[right+1]){
                        right--;
                    }
                }
                else if(sum<-nums[i]){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        return l1;
    }
}
