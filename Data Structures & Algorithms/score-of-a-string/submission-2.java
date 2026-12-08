
class Solution {
    public int scoreOfString(String s) {
        int n = s.length();

        int total_score = 0;

        for (int i = 0; i < n - 1; i++) {
            total_score += Math.abs(s.charAt(i) - s.charAt(i + 1));
        }

        return total_score;
    }
}
