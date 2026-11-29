class Solution {
    public boolean isPalindrome(String s) {
        String str = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int p1 = 0;
        int p2 = str.length() - 1;
        while(p1<p2) {
            if(str.charAt(p1) != str.charAt(p2)) return false;
            else {
                p1++;
                p2--;
            }
        }
        return true;
    }
}