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


class Solution {

    public ListNode reverseLL(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    public ListNode getKthNode(ListNode node, int k) {
        k--;

        while (node != null && k > 0) {
            node = node.next;
            k--;
        }

        return node;
    }

    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode temp = head;
        ListNode prevLast = null;

        while (temp != null) {

            ListNode kthNode = getKthNode(temp, k);

            if (kthNode == null) {
                if (prevLast != null) {
                    prevLast.next = temp;
                }
                break;
            }

            ListNode next = kthNode.next;
            kthNode.next = null;

            ListNode newHead = reverseLL(temp);

            if (prevLast == null) {
                head = newHead;
            } else {
                prevLast.next = newHead;
            }

            temp.next = next;

            prevLast = temp;
            temp = next;
        }

        return head;
    }
}
