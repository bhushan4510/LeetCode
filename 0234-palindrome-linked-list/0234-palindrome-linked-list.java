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
    public boolean isPalindrome(ListNode head) {
        ListNode s=head;
        ListNode f=head;
        while(f.next!=null && f.next.next!=null){
            s=s.next;
            f=f.next.next;

        }
        
        
        ListNode b= reverseList(s.next);
        s=null;
        ListNode a=head;

        while(a!=null && b!=null){
            if(a.val!=b.val) return false;
            a=a.next;
            b=b.next;
        }
        return true;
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