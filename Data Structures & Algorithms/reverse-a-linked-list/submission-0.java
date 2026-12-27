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
        if(head==null){
            return null;
        }
        if(head!=null&&head.next==null){
            return head;
        }
        if(head!=null &&head.next!=null && head.next.next==null){
            ListNode temp=head;
            temp=temp.next;
            temp.next=head;
            head.next=null;
            head=temp;
            System.out.print('1');
            return head;
        }
        ListNode pre=head;
        ListNode curr=head.next;
        ListNode next=head.next.next;
        if(pre!=null&&curr!=null&&next!=null){
            pre.next=null;
            curr.next=pre;
            pre=curr;
            curr=next;
            next=next.next;
        }
        while(pre!=null&&curr!=null&&next!=null){
            head=pre;
            curr.next=pre;
            pre=curr;
            curr=next;
            next=next.next;
        }
        if(pre!=null&&curr!=null){
            head=pre;
            curr.next=pre;
            pre=curr;
            curr=next;
        }
        if(pre!=null){
            head=pre;
            curr=next;
        }
        return head;
    }
}
