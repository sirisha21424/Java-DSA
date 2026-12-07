import java.util.*;
class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
}
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
             ListNode temp=new ListNode() ;
        ListNode dummy=temp;
        while(list1!=null && list2!=null)
        {   if(list1.val<=list2.val)
            {   ListNode t=new ListNode(list1.val);
                temp.next=t;
                temp=temp.next;
                list1=list1.next;
            }
            else
            {   ListNode t=new ListNode(list2.val);
                temp.next=t;
                temp=temp.next;
                list2=list2.next;
            }
        }
        if(list1!=null)
        {   temp.next=list1;
        }
        else if(list2!=null)
        {   temp.next=list2;
        }
        return dummy.next;

    }
}