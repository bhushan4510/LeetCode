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
    public int pairSum(ListNode head) {
        
          ListNode s=head;
        ListNode f=head;
        while(f.next!=null && f.next.next!=null){
            s=s.next;
            f=f.next.next;

        }
        
        // reverse second hlaf of LinkedList
        ListNode b= reverseList(s.next);
        s=null;
        ListNode a=head;
       // compare both hlaf ,   becuse of this condition odd case also run '''a!=null && b!=null'''
       int max=0;
        while(a!=null && b!=null){
            if((a.val+b.val)>max) {
                max=a.val+b.val;
            }
            a=a.next;
            b=b.next;
        }

        return max;
    }

     public ListNode reverseList(ListNode head) {
      
     ListNode prev=null;
        ListNode forv=prev;
        ListNode curr=head;

        while(curr!=null){
            forv=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forv;

        }
        return prev;
     }
}