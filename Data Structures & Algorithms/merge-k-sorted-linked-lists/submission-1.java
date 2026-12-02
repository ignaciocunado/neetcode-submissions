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
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        return divide(lists, 0, lists.length - 1);
    }

    private ListNode divide(ListNode[] lists, int lo, int hi) {
        if (lo == hi) {
            return lists[lo];
        }
        int mid = lo + (hi - lo) / 2;
        ListNode left = divide(lists, lo, mid);
        ListNode right = divide(lists, mid + 1, hi);
        return mergeTwo(left, right);
    }

    private ListNode mergeTwo(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode node = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                node.next = list1;
                list1 = list1.next;
            } else {
                node.next = list2;
                list2 = list2.next;
            }
            node = node.next;
        }

        node.next = (list1 != null) ? list1 : list2;
        return dummy.next;
    }
}



// Trivial solution
// class Solution {
//     public ListNode mergeKLists(ListNode[] lists) {
//         if(lists == null || lists.length == 0) {
//             return null;
//         }

//         if(lists.length == 1) {
//             return lists[0];
//         }

//         ListNode l1 = lists[0];

//         for(int i = 1; i < lists.length; i++) {
//             l1 = mergeSort(l1, lists[i]);
//         }

//         return l1;
//     }

//     private ListNode mergeSort(ListNode list1, ListNode list2) {
//         ListNode newHead = new ListNode(-1);
//         ListNode node = newHead;

//         ListNode node1 = list1;
//         ListNode node2 = list2;

//         while(node1 != null && node2 != null) {
//             if(node1.val < node2.val) {
//                 node.next = new ListNode(node1.val);
//                 node = node.next;
//                 node1 = node1.next;
//             }
//             else {
//                 node.next = new ListNode(node2.val);
//                 node = node.next;
//                 node2 = node2.next;
//             }
//         }

//         while(node1 != null) {
//             node.next = new ListNode(node1.val);
//             node1 = node1.next;
//             node = node.next;
//         }
//         while(node2 != null) {
//             node.next = new ListNode(node2.val);
//             node2 = node2.next;
//             node = node.next;
//         }

//         return newHead.next;
//     }
// }
