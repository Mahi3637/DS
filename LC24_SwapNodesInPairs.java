public class LC24_SwapNodesInPairs {

    /**
     * Represents a single node in a singly linked list.
     */
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    /**
     * Manual helper class for building, traversing, and formatting singly linked lists.
     */
    static class LinkedListHelper {
        ListNode fromArray(int[] values) {
            ListNode dummy = new ListNode(0);
            ListNode tail = dummy;

            for (int i = 0; i < values.length; i++) {
                tail.next = new ListNode(values[i]);
                tail = tail.next;
            }

            return dummy.next;
        }

        String toFormattedString(ListNode head) {
            String output = "[";
            ListNode current = head;

            while (current != null) {
                output = output + current.val;
                if (current.next != null) {
                    output = output + ", ";
                }
                current = current.next;
            }

            output = output + "]";
            return output;
        }
    }

    static class Solution {
        public ListNode swapPairs(ListNode head) {
            // TODO: Implement your solution here using a dummy head
            if(head == null && head.next == null){
                return null;

            }

            ListNode dh = new ListNode(0, head);
            return null;
        }
    }

    public static void main(String[] args) {
        LinkedListHelper helper = new LinkedListHelper();
        Solution solution = new Solution();

        ListNode test1 = helper.fromArray(new int[]{1, 2, 3, 4});
        System.out.println("Test 1 output: " + helper.toFormattedString(solution.swapPairs(test1)));
        System.out.println("Test 1 expected: [2, 1, 4, 3]");

        ListNode test2 = helper.fromArray(new int[]{});
        System.out.println("Test 2 output: " + helper.toFormattedString(solution.swapPairs(test2)));
        System.out.println("Test 2 expected: []");

        ListNode test3 = helper.fromArray(new int[]{1});
        System.out.println("Test 3 output: " + helper.toFormattedString(solution.swapPairs(test3)));
        System.out.println("Test 3 expected: [1]");

        ListNode test4 = helper.fromArray(new int[]{1, 2, 3});
        System.out.println("Test 4 output: " + helper.toFormattedString(solution.swapPairs(test4)));
        System.out.println("Test 4 expected: [2, 1, 3]");
    }
}