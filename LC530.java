import java.util.LinkedList;
import java.util.Queue;

public class LC530 {

    // LeetCode 530: Minimum Absolute Difference in BST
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
    private static void runTest(String name, Integer[] input, int expected) {
        TreeNode root = buildTree(input);
        int actual = getMinimumDifference(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(name + " -> Expected: " + expected + ", Got: " + actual + " [" + status + "]");
    }

    // =========================================================================
    // TODO: Write your solution here
    // Return the minimum absolute difference between the values of any two different nodes.
    // =========================================================================
    public static int getMinimumDifference(TreeNode root) {
        // Your code here
        return 0;
    }

    public static void main(String[] args) {
        // Example 1: [4,2,6,1,3] -> Expected: 1
        runTest("Test 1 (Standard BST)",
                new Integer[]{4, 2, 6, 1, 3}, 1);

        // Example 2: [1,0,48,null,null,12,49] -> Expected: 1
        runTest("Test 2 (Larger values)",
                new Integer[]{1, 0, 48, null, null, 12, 49}, 1);

        // Edge Case 1: Closest pair is non-adjacent in the tree (ancestor vs deep descendant)
        // Sorted values: [12, 227, 236, 701, 911] -> min diff = 236 - 227 = 9
        runTest("Test 3 (Non-adjacent nodes)",
                new Integer[]{236, 104, 701, null, 227, null, 911}, 9);

        // Edge Case 2: Two nodes only
        runTest("Test 4 (Two nodes)",
                new Integer[]{10, null, 25}, 15);
    }
}