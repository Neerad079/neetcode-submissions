// import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> count = new HashMap<>();
        // counting the frequency
       for(int index:nums){
            count.put(index,count.getOrDefault(index,0)+1);
        }
        int[] result = new int[k];
        for(int i=0; i<k; i++){
            int bestValue=0;
            int bestNum=0;
            for(Map.Entry<Integer,Integer> entry: count.entrySet()){
                if(entry.getValue()>bestValue){
                    bestValue=entry.getValue();
                    bestNum= entry.getKey();
                }
            }
            result[i]=bestNum;
            count.remove(bestNum);
        }
        return result;
    }
}
