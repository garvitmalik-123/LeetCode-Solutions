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
        ArrayList<ListNode>list=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            list.add(temp);
            temp=temp.next;
        }
        int len=list.size();
        ListNode revhead=list.get(len-1);
        ListNode ptr=revhead;
        for(int i=list.size();i>0;i--){
            ptr.next=list.get(i-1);
            ptr=ptr.next;
        }
        ptr.next=null;
        return revhead;
    }
}