class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] merge = new int[m+n];
        int i=0; // for nums1 -> m
        int j=0; // for nums2 -> n
        int indx=0;

        while(i<m && j<n){
            if(nums1[i]<=nums2[j]){
                merge[indx]=nums1[i];
                indx++;
                i++;
            }
            else if(nums2[j]<nums1[i]){
                merge[indx]=nums2[j];
                j++;
                indx++;
            }
            }

            while(j<n){
                merge[indx]=nums2[j];
                j++;
                indx++;
            }
            while(i<m){
                merge[indx]=nums1[i];
                i++;
                indx++;
            }
        
        
        for(int k=0;k<(n+m);k++){
            nums1[k]=merge[k];
        }
    }
}