class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        // adding elements in set
        for(int num:nums){
            set.add(num);
        }

        int longest=0;
        for(int x: set){
            if(!set.contains(x-1)){
                int current=x;
                int length=1;
            
            while(set.contains(current+1)){
                current++;
                length++;
            }
            if(length>longest){
                longest=length;
            }
            }
            
        }
        return longest;
    }
}
