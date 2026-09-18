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
    public ListNode sortList(ListNode head) {
        if(head==null ) return head;
        if(head.next==null) return head;
        ListNode s =head;
        ListNode f=head;

        while(f.next!=null && f.next.next!=null){

            f=f.next.next;
            s=s.next;
        }

        ListNode head2=s.next;
        s.next=null;
       head= sortList(head);
        head2=sortList(head2);
      return merge(head,head2);

    }
      public ListNode merge(ListNode list1, ListNode list2) {
     ListNode i=list1;
     ListNode j=list2;
     ListNode dummy=new ListNode(-1);
     ListNode d=dummy;

     while(i!=null && j!=null){
        
        if(i.val<j.val){
          d.next=i;
          i=i.next;
          d=d.next;
        }else{
            d.next=j;
            j=j.next;
            d=d.next;
        }
     }
       if(i==null){
        d.next=j;
       }else{
        d.next=i;
       }
      return dummy.next;
    }
}