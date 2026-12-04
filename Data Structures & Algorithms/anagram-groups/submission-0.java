class Solution {

    public List<List<String>> groupAnagrams(String[] strs) {
        // 1 sort the words
        HashMap<String, List<String>> output = new HashMap<>();
        for(String words:strs){
            char[] chars = words.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            if(!output.containsKey(key)){
                output.put(key, new ArrayList<>());
            }
            output.get(key).add(words);
        }
        return new ArrayList<>(output.values());
    }
}
