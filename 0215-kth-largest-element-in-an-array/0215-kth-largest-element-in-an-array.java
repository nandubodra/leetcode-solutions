class Solution {
    public int findKthLargest(int[] nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int num : nums) {
            pq.offer(num);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        return pq.peek();
    }
}
    // boolean[] visited = new boolean[nums.length];

    // int ans = 0;

    // while (k-- > 0) {

    //     int max = Integer.MIN_VALUE;
    //     int index = -1;

    //     for (int i = 0; i < nums.length; i++) {
    //         if (!visited[i] && nums[i] > max) {
    //             max = nums[i];
    //             index = i;
    //         }
    //     }

    //     visited[index] = true;
    //     ans = max;
    // }

    // return ans;
//    }
// }