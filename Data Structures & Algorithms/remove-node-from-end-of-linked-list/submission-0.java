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
        if(head==null){
            return null;
        }
        int size=0;
        ListNode cur=head;
        while(cur!=null){
            size++;
            cur=cur.next;
        }

        int deleted=size-n;
        if(deleted==0){
            return head.next;
        }
        int index=1;
        cur=head;

         while( index<deleted){
             cur=cur.next;
             index++;
        }
        cur.next=cur.next.next;
        return head;

      


    }
}
