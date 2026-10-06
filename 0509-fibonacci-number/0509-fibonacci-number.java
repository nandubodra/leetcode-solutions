class Solution {
    public int fib(int n) {
        // 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, …
        if(n == 0) return 0;
        if(n == 1 || n == 2) return 1;
        int a = 0;
        int b = 1;
        for(int i=2;i<=n;i++) {
            int temp = a+b;
                 a = b;
                 b = temp;
        }
        return b;
    }
}