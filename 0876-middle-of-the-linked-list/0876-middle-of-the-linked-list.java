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
    public ListNode middleNode(ListNode head) {
        ListNode temp = head;
        int counter = 0;
        while(temp != null){
            temp = temp.next;
            counter++;
        }
       counter = counter / 2;
        ListNode temp2 = head;
        for(int i = 0;i < counter;i++){
            temp2 = temp2.next;
        }
        return temp2;
    }
}