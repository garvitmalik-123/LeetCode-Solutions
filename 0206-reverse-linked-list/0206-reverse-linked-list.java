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
        Stack<ListNode>stack=new Stack<>();
        ListNode temp=head;
        while(temp!=null){
            stack.push(temp);
            temp=temp.next;
        }
        ListNode revHead=stack.pop();
        ListNode ptr=revHead;
        while(!stack.isEmpty()){
            ptr.next=stack.pop();
            ptr=ptr.next;
        }
        ptr.next=null;
        return revHead;
    }
}