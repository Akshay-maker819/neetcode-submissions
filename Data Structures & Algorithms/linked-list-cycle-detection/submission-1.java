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
    public boolean hasCycle(ListNode head) {
        if(head == null){
            return false;
        }
        HashMap<Integer,Integer> map=new HashMap();
        ListNode temp=head;
        while(temp.next != null){
            if(map.containsKey(temp.next.val)){
                return true;
            }
            map.put(temp.next.val,0);
            temp=temp.next;
        
        }
        return false;
    }
}
