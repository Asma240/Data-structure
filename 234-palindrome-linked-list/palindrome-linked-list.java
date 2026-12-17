
class Solution {
    public boolean isPalindrome(ListNode head) {
       ListNode fast=head;
       ListNode slow=head;
       while(fast!=null && fast.next!=null){
        fast=fast.next.next;
        slow= slow.next;
       } 
       if(fast!=null){
        slow=slow.next;
       }
        slow=ReverseList(slow);
        fast=head;
       
       while(slow!=null){
        if(fast.val !=slow.val){
            return false;
        }

            fast=fast.next;
            slow=slow.next;
        
       
       }
       return true;

        
        
    }

private ListNode ReverseList(ListNode head){
     ListNode temp=head;
     ListNode prev = null;

     while(temp!=null){
        ListNode current = temp.next;
        temp.next=prev;
        prev=temp;
        temp= current;

     }
     return prev;
    
}
}