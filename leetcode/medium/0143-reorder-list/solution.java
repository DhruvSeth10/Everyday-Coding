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
    public void reorderList(ListNode head) {
        if (head == null) return;
        List<ListNode> list = new ArrayList<>();

        for (ListNode curr=head; curr != null; curr = curr.next)
            list.add(curr);

        int i = 0;
        int j = list.size()-1;

        while (i < j) {
            list.get(i++).next = list.get(j);
            if (i == j) break;
            list.get(j--).next = list.get(i);
        }

        list.get(i).next = null;
    }
}