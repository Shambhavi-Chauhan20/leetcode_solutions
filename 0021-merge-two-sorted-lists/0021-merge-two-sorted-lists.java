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
    public ListNode InsertEnd(ListNode head,int data){
        ListNode  n = new ListNode(data);
        if(head==null){
            head = n;
            return head;
        }else{
        ListNode ptr = head;
            while(ptr.next!=null){
                ptr=ptr.next;
            }
            ptr.next = n;
        }
        return head;
    }
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head=null;
        ListNode ptr1 = list1;
        ListNode ptr2 = list2;

        while(ptr1!=null&&ptr2!=null){
            if(ptr1.val<=ptr2.val){
                head = InsertEnd(head,ptr1.val);
                ptr1 = ptr1.next;
            }else{
                head = InsertEnd(head,ptr2.val);
                ptr2 = ptr2.next;
            }
        }
        while(ptr1!=null){
            head = InsertEnd(head,ptr1.val);
            ptr1 = ptr1.next;
        }while(ptr2!=null){
            head = InsertEnd(head,ptr2.val);
            ptr2 = ptr2.next;
        }
        return head;
    }
}