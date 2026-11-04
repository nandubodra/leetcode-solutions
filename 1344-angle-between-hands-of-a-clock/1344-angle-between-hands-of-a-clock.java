class Solution {
    public double angleClock(int hour, int minutes) {
        double x = minutes * 6;
        double y = hour%12*30 + minutes*0.5;
        double z =  Math.abs(x-y);
        return Math.min(z, 360-z);
    }
}