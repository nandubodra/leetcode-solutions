
// Use Sieve of Eratosthenes :
class Solution {
    public int countPrimes(int n) {
        boolean[] prime = new boolean[n];

        Arrays.fill(prime, true);

        int count = 0;

        for(int i = 2; i < n; i++) {
            if(prime[i]) {
                count++;

                for(int j = i + i; j < n; j += i) {
                    prime[j] = false;
                }
            }
        }
        return count;
    }
}

// es code me Time limit exceeded aa rhi hai 
// class Solution {
//     public int countPrimes(int n) {
//         int count = 0;

//         for(int i = 2; i < n; i++) {
//             int j;
//             for(j = 2; j < i; j++) {
//                 if(i % j == 0) break;
//             }
//             if(j == i) count++;
//         }

//         return count;
//     }
// }