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
    public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode dummy=new ListNode(-1);
        dummy.next=head;
        ListNode curr=head;
        while(curr.next!=null){
            ListNode next=curr.next;
            curr.next=next.next;
            next.next=head;
            dummy.next=next;
            head=next;
        }
        return dummy.next;
    
    }
}