class Solution {
    public boolean isAnagram(String s, String t) {
        // base case if the lengths are not equal
        if(s.length()!=t.length()){
            return false;
        }
        int [] count = new int[26]; // creating an array for each 26 alphabet to store their frequency
        for(int i=0;i<s.length();i++){
            count[s.charAt(i)-'a']++;
            count[t.charAt(i)-'a']--;
        }
        for(int i:count){
            if(i!=0){
                return false;
            }
        }
        return true;
    }
}
