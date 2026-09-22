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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0) return null;
        ArrayList<ListNode> arr=new ArrayList<>();
        for(ListNode n: lists) arr.add(n);
        while(arr.size()>1){
            ListNode a= arr.get(arr.size()-1);
            arr.remove(arr.size()-1);
            ListNode b=arr.get(arr.size()-1);
            arr.remove(arr.size()-1);
            ListNode c=merge(a,b);
            arr.add(c);
        }
        return arr.get(0);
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