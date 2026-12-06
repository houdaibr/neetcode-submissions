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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode cur=list1;
        ListNode cur1=list2;
        ListNode res= new ListNode();
        ListNode p=res;

        while(cur!=null && cur1!=null){
            
            while( cur1!=null && cur1.val<=cur.val){
                p.next=cur1;
               cur1=cur1.next;
               p=p.next;
            }
            p.next=cur;
            p=p.next;
            cur=cur.next;
        }
        if(cur1!=null){
            p.next=cur1;
            cur1=cur1.next;
            p=p.next;

        } 
        if(cur!=null){
        p.next=cur;
            cur=cur.next;
            p=p.next;

        }
        return res.next;
    }
}