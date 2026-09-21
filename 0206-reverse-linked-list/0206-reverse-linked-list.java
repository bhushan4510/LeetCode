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
  //  public ListNode reverseList(ListNode head) {
        //    if (head == null || head.next == null) {
        //     return head;
        // }

        // ListNode temp=head;
        // ArrayList<ListNode> a=new ArrayList<>();
        // while(temp!=null){
        //     a.add(temp);
        //     temp=temp.next;
        // }
        // int n=a.size();
        // for(int i=n-1; i>=1; i--){
        //     a.get(i).next=a.get(i-1);
        // }
        // a.get(0).next=null;

        // return a.get(n-1);
    //}
    //  public ListNode reverseList(ListNode head) {

    //     ListNode prev=null;
    //     ListNode forv=prev;
    //     ListNode curr=head;

    //     while(curr!=null){
    //         forv=curr.next;
    //         curr.next=prev;
    //         prev=curr;
    //         curr=forv;

    //     }
    //     return prev;
    // }
     public ListNode reverseList(ListNode head) {
      
      if(head==null||head.next==null) return head; 
       ListNode a=head.next;
       head.next=null;
       ListNode b=reverseList(a);
       a.next=head;
       return b;

     }
}