
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();

        int no = 0;
        int yes = 0;

        for (int j = 0; j < t.length(); j++) {

            char c = t.charAt(j);

            int prev = no;

            // Match without replacement
            if (no < n && s.charAt(no) == c) {
                no++;
            }

            // Match with an existing replacement state
            if (yes < n && s.charAt(yes) == c) {
                yes++;
            }

            // Use one replacement
            if (prev < n) {
                yes = Math.max(yes, prev + 1);
            }
        }

        return yes == n;
    }
}
