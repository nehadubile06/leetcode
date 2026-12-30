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
    public void reorderList(ListNode head) {
        ArrayList<ListNode>l1=new ArrayList<>();
        ListNode temp=head;
        if(head==null || head.next==null)
        {
            return;
        }
        while(temp!=null)
        {
            l1.add(temp);
            temp=temp.next;
        }
        int n=l1.size()-1;
         int left=0,right=n;

      while(left<right)
      {
        l1.get(left).next=l1.get(right);
        left++;
        if(left>=right)
        {
            break;
        }
        l1.get(right).next=l1.get(left);
        right--;
      }
      l1.get(left).next = null;
    }
}