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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int c=0;
        ListNode temp=head;
        while(temp!=null){
            c++;
            temp=temp.next;
        }
        int x=c-n;
        temp=head;
        if(x==0){
            head=head.next;
        }
        else if(x==c-1){
            while(x>1){
                temp=temp.next;
                x--;
            }
            temp.next=null;
            System.out.print('a');
        }
        else{
            while(x>1){
                temp=temp.next;
                x--;
            }
            temp.next=temp.next.next;
        }
        return head;
    }
}
