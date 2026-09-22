class Solution {
     public ListNode swapPairs(ListNode head) {
    if(head==null || head.next==null) return head;
    ListNode dummy =new ListNode(-1);
    ListNode a=head;
    ListNode b=head.next;
    ListNode c=dummy;

    while(a!=null && b!=null){
        c.next=b;
        a.next=b.next;
        b.next=a;
        c=a;
        a=a.next;
        if(a!=null) b=a.next;
    }
    return dummy.next;
     }
    // public ListNode swapPairs(ListNode head) {

    //     if (head == null || head.next == null)
    //         return head;

    //     ListNode d1 = new ListNode(-1);
    //     ListNode d2 = new ListNode(-1);

    //     ListNode t = head;
    //     ListNode t1 = d1;
    //     ListNode t2 = d2;

    //     int count = 1;

    //     while (t != null) {

    //         ListNode next = t.next;  // save next node
    //         t.next = null;           // disconnect current node

    //         if (count % 2 == 0) {
    //             t1.next = t;
    //             t1 = t1.next;
    //         } else {
    //             t2.next = t;
    //             t2 = t2.next;
    //         }

    //         t = next;
    //         count++;
    //     }

    //     t1 = d1.next;   // even-position nodes
    //     t2 = d2.next;   // odd-position nodes

    //     ListNode dummy = new ListNode(-1);
    //     ListNode t3 = dummy;

    //     count = 1;

    //     while (t1 != null && t2 != null) {

    //         if (count % 2 == 1) {
    //             t3.next = t1;
    //             t1 = t1.next;
    //         } else {
    //             t3.next = t2;
    //             t2 = t2.next;
    //         }

    //         t3 = t3.next;
    //         count++;
    //     }

    //     if (t1 != null)
    //         t3.next = t1;
    //     else
    //         t3.next = t2;

    //     return dummy.next;
    // }
}