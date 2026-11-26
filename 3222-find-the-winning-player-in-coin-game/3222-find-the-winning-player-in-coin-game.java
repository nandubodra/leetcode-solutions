class Solution {
    public String winningPlayer(int x, int y) {
     int count = Math.min(x, y / 4);
        if (count % 2 == 1) {
            return "Alice";
        } else {
            return "Bob";
        }
    }
}