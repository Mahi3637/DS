import java.util.LinkedList;
import java.util.Queue;

public class LC104 {

    // LeetCode 104: Maximum Depth of Binary Tree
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
    // Example: new Integer[]{3, 9, 20, null, null, 15, 7}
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
        int actual = maxDepth(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(name + " -> Expected: " + expected + ", Got: " + actual + " [" + status + "]");
    }

    // =========================================================================
    // TODO: Write your solution here
    // =========================================================================
    public static int maxDepth(TreeNode root) {
        // Your code here
        if (root == null){
            return 0;
        }
        
            int leftPart = maxDepth(root.left);
            int rightPart = maxDepth(root.right);

            if(leftPart > rightPart){
                return leftPart +1;
            }
        
        
        return rightPart + 1;
    }

    public static void main(String[] args) {
        // Example 1: [3,9,20,null,null,15,7] -> Expected: 3
        Integer[] test1 = {3, 9, 20, null, null, 15, 7};
        runTest("Test 1 (Standard tree)", test1, 3);

        // Example 2: [1,null,2] -> Expected: 2
        Integer[] test2 = {1, null, 2};
        runTest("Test 2 (Right-skewed 2 nodes)", test2, 2);

        // Edge Case 1: Empty tree -> Expected: 0
        Integer[] test3 = {};
        runTest("Test 3 (Empty tree)", test3, 0);

        // Edge Case 2: Single node -> Expected: 1
        Integer[] test4 = {42};
        runTest("Test 4 (Single node)", test4, 1);

        // Edge Case 3: Deeper left-skewed tree -> Expected: 4
        Integer[] test5 = {1, 2, null, 3, null, 4};
        runTest("Test 5 (Left-skewed)", test5, 4);
    }
}