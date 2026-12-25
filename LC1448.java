import java.util.LinkedList;
import java.util.Queue;

public class LC1448 {

    // LeetCode 1448: Count Good Nodes in Binary Tree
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
        int actual = goodNodes(root);
        String status = (actual == expected) ? "PASS" : "FAIL";
        System.out.println(name + " -> Expected: " + expected + ", Got: " + actual + " [" + status + "]");
    }

    // =========================================================================
    // TODO: Write your solution here
    // A node X is "good" if on the path from root to X there are no nodes
    // with a value greater than X.val. Return the count of good nodes.
    // =========================================================================
    public static int goodNodes(TreeNode root) {
        // Your code here
        if (root == null){
            return 0;
        }
        return countGood(root, root.val);
    }
        public static int countGood(TreeNode Node, int maxSoFar){
            if(Node == null){
                return 0;
            }
            int count = 0;
            if(Node.val >= maxSoFar){
                count =1;
                maxSoFar = Node.val;
            }
            count += countGood(Node.left, maxSoFar);
             count += countGood(Node.right, maxSoFar);
             
        return count;
    }

    public static void main(String[] args) {
        // Example 1: [3,1,4,3,null,1,5] -> Good nodes: 3, 3, 4, 5 -> Expected: 4
        runTest("Test 1 (Standard tree)",
                new Integer[]{3, 1, 4, 3, null, 1, 5}, 4);

        // Example 2: [3,3,null,4,2] -> Good nodes: 3, 3, 4 -> Expected: 3
        runTest("Test 2 (Left-heavy with duplicates)",
                new Integer[]{3, 3, null, 4, 2}, 3);

        // Example 3: [1] -> Good nodes: 1 -> Expected: 1
        runTest("Test 3 (Single node)",
                new Integer[]{1}, 1);

        // Edge Case 1: Empty tree -> Expected: 0
        runTest("Test 4 (Empty tree)",
                new Integer[]{}, 0);

        // Edge Case 2: Negative values -> Good nodes: -1, -1 -> Expected: 2
        runTest("Test 5 (Negative values)",
                new Integer[]{-1, -2, -1, -3}, 2);
    }
}