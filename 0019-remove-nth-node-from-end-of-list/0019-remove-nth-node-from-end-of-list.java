class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int l=0;
        for(ListNode i=head;i!=null;i=i.next) l++;
        if(l==n) return head.next;
        ListNode s=head;
        for(int i=0;i<l-n-1;i++) s=s.next;
        s.next=s.next.next;
        return head;
    }
}