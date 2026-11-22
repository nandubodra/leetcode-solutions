class Solution {
    public String addBinary(String a, String b) {
    // 👉 “ Ye logic sahi direction me hai, but Java Integer limit ke wajah se production/LeetCode me fail ho raha hai”
    //   Integer x = Integer.valueOf(a, 2);
    //     int y = x.intValue();
    //   Integer p = Integer.valueOf(b,2);
    //     int q = p.intValue();
    //       int z = y+q;
        
    //     return Integer.toBinaryString(z);


        StringBuilder sb = new StringBuilder();

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry > 0) {

            int sum = carry;

            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';

            sb.append(sum % 2);
            carry = sum / 2;
        }

        return sb.reverse().toString();
    
    } 
}