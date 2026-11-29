class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();
        int n = strs.length;

        Arrays.sort(strs);

        String first = strs[0];
        String last = strs[n-1];

        int m = Math.min(first.length(), last.length());
        for(int i=0; i<m; i++) {
            if(first.charAt(i) != last.charAt(i)) {
                break;
            } else {
                sb.append(first.charAt(i));
            }
        }


        return sb.toString();
    }
}