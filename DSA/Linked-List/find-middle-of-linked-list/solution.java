
/*Definition for Singly Linked List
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
*/

class Solution {
    public ListNode middleOfLinkedList(ListNode head) {
        ListNode temp = head;
        int count = 0;

        while(temp != null){
            count += 1;
            temp = temp.next;
        }

        int mp = (count) /2 +1;

        ListNode mn = head;
        for(int i =1; i<mp; i++){
            mn = mn.next;
        }

        return mn;
    }
}
