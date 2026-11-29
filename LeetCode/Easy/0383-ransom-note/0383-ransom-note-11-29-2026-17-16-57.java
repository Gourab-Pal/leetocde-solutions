class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character, Integer> rMap = new HashMap<>();
        Map<Character, Integer> mMap = new HashMap<>();

        int n = ransomNote.length();
        int m = magazine.length();

        for(int i=0; i<n; i++) {
            char c = ransomNote.charAt(i);
            int count = rMap.getOrDefault(c, 0);
            rMap.put(c, count+1);
        }

        for(int j=0; j<m; j++) {
            char c = magazine.charAt(j);
            int count = mMap.getOrDefault(c, 0);
            mMap.put(c, count+1);
        }

        if(rMap.size() > mMap.size()) return false;

        for(Map.Entry<Character, Integer> entry : rMap.entrySet()) {
            char key = entry.getKey();
            int val = entry.getValue();

            if(!mMap.containsKey(key)) return false;

            if(mMap.get(key) < val) return false;
        }

        return true;
    }
}