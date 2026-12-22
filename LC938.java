import java.util.LinkedList;
import java.util.Queue;

public class LC938 {

    // LeetCode 938: Range Sum of BST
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
    private static void runTest(String name, Integer[] input, int low, int high, int expected) {
        TreeNode root = buildTree(input);
        int actual = rangeSumBST(root, low, high);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(name + " [" + low + ", " + high + "] -> Expected: "
                + expected + ", Got: " + actual + " [" + status + "]");
    }

    // =========================================================================
    // TODO: Write your solution here
    // Return the sum of values of all nodes with a value in the inclusive range [low, high].
    // =========================================================================
    public static int rangeSumBST(TreeNode root, int low, int high) {
        // Your code here
        if(root == null){
            return 0;
        }
        if(root.val < low){
            return rangeSumBST(root.right, low, high);
        }
        if(root.val > low){
            return rangeSumBST(root.left, low, high);
        }
        return root.val + rangeSumBST(root.right, low, high)+ rangeSumBST(root.left, low, high);
    }

    public static void main(String[] args) {
        // Example 1: [10,5,15,3,7,null,18], low=7, high=15 -> 7 + 10 + 15 = 32
        runTest("Test 1 (Standard BST)",
                new Integer[]{10, 5, 15, 3, 7, null, 18}, 7, 15, 32);

        // Example 2: [10,5,15,3,7,13,18,1,null,6], low=6, high=10 -> 6 + 7 + 10 = 23
        runTest("Test 2 (Deeper BST)",
                new Integer[]{10, 5, 15, 3, 7, 13, 18, 1, null, 6}, 6, 10, 23);

        // Edge Case 1: Empty tree
        runTest("Test 3 (Empty tree)",
                new Integer[]{}, 5, 10, 0);

        // Edge Case 2: No nodes in range
        runTest("Test 4 (No nodes in range)",
                new Integer[]{10, 5, 15}, 20, 30, 0);

        // Edge Case 3: Single node matching exact boundary
        runTest("Test 5 (Single node match)",
                new Integer[]{8}, 8, 8, 8);
    }
}