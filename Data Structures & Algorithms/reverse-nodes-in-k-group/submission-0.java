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
    public ListNode reverseKGroup(ListNode head, int k) {
        List<List<ListNode>> toReverse = new ArrayList<>();
        
        ListNode traverse = head;
        int counter = 0;
        while(traverse != null) {
            if(counter % k == 0) {
                toReverse.add(new ArrayList<>());
            }

            toReverse.get(counter / k).add(traverse);
            counter++;
            traverse = traverse.next;
        }

        reverse(toReverse, k);
        List<ListNode> flat = flatten(toReverse);

        for(int i = 0; i < flat.size() - 1; i++) {
            flat.get(i).next = flat.get(i + 1);
        }

        flat.get(flat.size() - 1).next = null;

        return flat.get(0);
    }

    private void reverse(List<List<ListNode>> toReverse, int k) {
        for(List<ListNode> l : toReverse){
            if(l.size() < k) {
                continue;
            }
            Collections.reverse(l);
        }
    }

    private List<ListNode> flatten(List<List<ListNode>> list) {
        return list.stream().flatMap(List::stream).toList();
    }
}
