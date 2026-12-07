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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode pointer1=l1;
         ListNode pointer2=l2;

        ListNode res= new ListNode();
        ListNode pointer=res;
          int carrier=0;
          int sum=0;
        while(pointer1!=null || pointer2!=null){
            sum=carrier;
            if(pointer2!=null){
                sum+=pointer2.val;
                            pointer2=pointer2.next;

            }
              if(pointer1!=null){
                sum+=pointer1.val;
                            pointer1=pointer1.next;

            }
            pointer.val=sum%10;
            carrier=sum/10;
            if(pointer1!=null || pointer2!=null){
                 pointer.next=new ListNode();

                pointer=pointer.next;
            }
        }
        if(carrier!=0){
            ListNode node = new ListNode(carrier);
            pointer.next=node;
        }
        return res;
       
    }
}
