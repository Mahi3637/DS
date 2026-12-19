import java.util.LinkedList;
import java.util.Queue;

public class LC543 {

    // LeetCode 543: Diameter of Binary Tree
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
    // Example: new Integer[]{1, 2, 3, 4, 5}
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
    private static void runTest(String name, Integer[] input, int expected) {
        TreeNode root = buildTree(input);
        int actual = diameterOfBinaryTree(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(name + " -> Expected: " + expected + ", Got: " + actual + " [" + status + "]");
    }

    // =========================================================================
    // TODO: Write your solution here
    // Note: Diameter is the number of EDGES on the longest path between any two nodes.
    // =========================================================================
    public static int diameterOfBinaryTree(TreeNode root) {
        // Your code here
        return 0;
    }

    public static void main(String[] args) {
        // Example 1: [1,2,3,4,5] -> Expected: 3 (path [4,2,1,3] or [5,2,1,3])
        runTest("Test 1 (Standard tree)",
                new Integer[]{1, 2, 3, 4, 5}, 3);

        // Example 2: [1,2] -> Expected: 1
        runTest("Test 2 (Two nodes)",
                new Integer[]{1, 2}, 1);

        // Edge Case 1: Empty tree -> Expected: 0
        runTest("Test 3 (Empty tree)",
                new Integer[]{}, 0);

        // Edge Case 2: Single node -> Expected: 0
        runTest("Test 4 (Single node)",
                new Integer[]{42}, 0);

        // Edge Case 3: Diameter does NOT pass through the root
        // Path: [6,4,2,5,7] = 4 edges, rooted at node 2 instead of 1
        runTest("Test 5 (Longest path skips root)",
                new Integer[]{1, 2, 3, 4, 5, null, null, 6, null, null, 7}, 4);
    }
}