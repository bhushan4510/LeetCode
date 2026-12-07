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
    public ListNode removeNodes(ListNode head) {
        
     Stack<ListNode> st= new Stack<ListNode>();
     ListNode temp=head;

     // Time: O(n). Space: O(n)
     while(temp!=null){
        if(st.empty()|| st.peek().val>=temp.val){
            st.push(temp);
            temp=temp.next;
        }else if(temp.val>st.peek().val){
            st.pop();
        }
     }

//     86
// ms
// Beats
// 5.45%
// Memory
// 143.92
// MB
// Beats
// 15.47%
     while(temp!=null){
       while(st.size()>0 && st.peek().val<temp.val){
        st.pop();
       }
       st.push(temp);
       temp=temp.next;

     }


     while(st.size()>0){
        ListNode top=st.pop();
        top.next=temp;
        temp=top;
     }

      return temp ;
    }
}