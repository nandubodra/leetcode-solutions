class Solution {
    public String[] findRelativeRanks(int[] score) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int num : score) {
            list.add(num);
        }
        list.sort(Collections.reverseOrder());
        String[] ans = new String[score.length];
        for(int i=0; i<score.length; i++) {
          int rank = list.indexOf(score[i]) + 1;

          if(rank == 1) ans[i] = "Gold Medal";
          else if(rank == 2) ans[i] = "Silver Medal";
          else if(rank == 3) ans[i] = "Bronze Medal";
          else 
          ans[i] = String.valueOf(rank);
        }
        return ans;
    }
}