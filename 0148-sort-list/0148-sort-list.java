/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
//  class Solution {
    // Time Complexity = O(N squere)
//     public ListNode sortList(ListNode head) {
//         if(head == null || head.next == null) {
//             return head;
//         }

//         ListNode a = new ListNode(0);
//         ListNode b = head;

//         while(b != null) {
//             ListNode nextNode = b.next;
//             ListNode prev = a;

//             while(prev.next != null && prev.next.val < b.val) {
//                 prev = prev.next;
//             }

//             b.next = prev.next;
//             prev.next = b; 

//             b = nextNode;
//         }

//         return a.next;
//     }
// }

  class Solution {
    public ListNode sortList(ListNode head) {

        if (head == null || head.next == null)
            return head;

        ListNode slow = head, fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode right = slow.next;
        slow.next = null;

        ListNode left = sortList(head);
        right = sortList(right);

        return merge(left, right);
    }

    ListNode merge(ListNode a, ListNode b) {

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        while (a != null && b != null) {
            if (a.val <= b.val) {
                temp.next = a;
                a = a.next;
            } else {
                temp.next = b;
                b = b.next;
            }
            temp = temp.next;
        }

        temp.next = (a != null) ? a : b;

        return dummy.next;
    }
}