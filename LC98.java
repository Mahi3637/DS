import java.util.LinkedList;
import java.util.Queue;

public class LC98 {

    // LeetCode 98: Validate Binary Search Tree
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {}

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    // Helper: Build a binary tree from LeetCode's level-order Integer array
    public static TreeNode buildTree(Integer[] levelOrder) {
        if (levelOrder == null || levelOrder.length == 0 || levelOrder[0] == null) {
            return null;
        }

        TreeNode root = new TreeNode(levelOrder[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        int i = 1;
        while (!queue.isEmpty() && i < levelOrder.length) {
            TreeNode curr = queue.poll();

            if (i < levelOrder.length && levelOrder[i] != null) {
                curr.left = new TreeNode(levelOrder[i]);
                queue.add(curr.left);
            }
            i++;

            if (i < levelOrder.length && levelOrder[i] != null) {
                curr.right = new TreeNode(levelOrder[i]);
                queue.add(curr.right);
            }
            i++;
        }

        return root;
    }

    // Helper: Print the tree level by level for quick visual verification
    public static void printLevelOrder(TreeNode root) {
        if (root == null) {
            System.out.println("[]");
            return;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int level = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            System.out.print("Level " + level + ": ");
            for (int i = 0; i < size; i++) {
                TreeNode curr = queue.poll();
                System.out.print(curr.val + " ");
                if (curr.left != null) queue.add(curr.left);
                if (curr.right != null) queue.add(curr.right);
            }
            System.out.println();
            level++;
        }
    }

    // Helper: Run and verify a single test case
    private static void runTest(String name, Integer[] input, boolean expected) {
        TreeNode root = buildTree(input);
        boolean actual = isValidBST(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(name + " -> Expected: " + expected + ", Got: " + actual + " [" + status + "]");
    }

    // =========================================================================
    // TODO: Write your solution here
    // Return true if the tree is a valid BST (strict left < node < right
    // across all ancestors, not just immediate children).
    // =========================================================================
    public static boolean isValidBST(TreeNode root) {
        // Your code here
        if(root == null){
            return false;
        }
        if(root.val > root.left.val){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        // Example 1: [2,1,3] -> true
        runTest("Test 1 (Valid 3-node BST)",
                new Integer[]{2, 1, 3}, true);

        // Example 2: [5,1,4,null,null,3,6] -> false (3 < 5 in right subtree)
        runTest("Test 2 (Invalid right subtree)",
                new Integer[]{5, 1, 4, null, null, 3, 6}, false);

        // Classic trap: immediate children look fine, but 6 < 5 violates ancestor bound
        runTest("Test 3 (Deep ancestor bound violation)",
                new Integer[]{5, 4, 6, null, null, 3, 7}, false);

        // Edge Case 1: duplicate values must be false (strict inequality)
        runTest("Test 4 (Duplicate value)",
                new Integer[]{2, 2, 2}, false);

        // Edge Case 2: Integer.MIN_VALUE / Integer.MAX_VALUE boundary test
        runTest("Test 5 (MIN_VALUE root)",
                new Integer[]{Integer.MIN_VALUE}, true);

        // Edge Case 3: Single node
        runTest("Test 6 (Single node)",
                new Integer[]{42}, true);
    }
}