class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String str :  strs) {
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String sortedKey = new String(arr);
            map.putIfAbsent(sortedKey, new ArrayList<String>());
            map.get(sortedKey).add(str);
        }

        return new ArrayList<>(map.values());
    }
}