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
        ListNode slow = head,
            fast=head.next;

        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode prev=null,
                curr=slow.next;

        while(curr!=null){
            ListNode temp=curr;
            curr=curr.next;
            temp.next=prev;
            prev=temp;
        }

        ListNode ptr1=head,
                ptr2=prev;
        
        int max_sum=Integer.MIN_VALUE;
        while(ptr1!=null && ptr2!=null){
            int sum=ptr1.val+ptr2.val;
            max_sum=Math.max(max_sum,sum);
            ptr1=ptr1.next;
            ptr2=ptr2.next;
        }

        return max_sum;
    }
}