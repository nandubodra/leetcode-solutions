class Solution {
    public boolean isPowerOfTwo(int n) {
        // int x;
          // int y;
        //  for(int i=0;i<n;i++) {
        //     y = (int)Math.pow(2,i);
        //     if(n==y) {
        //         return true;
                
        //     }
       //   }
        // return false;
        return n>0 && (n&(n-1))==0;
    }
    
}