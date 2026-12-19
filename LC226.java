
    
import java.util.LinkedList;
import java.util.Queue;

public class LC226 {

    // LeetCode 226: Invert Binary Tree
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
    // Example: new Integer[]{4, 2, 7, 1, 3, 6, 9}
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

    // Helper: Check if two binary trees are structurally identical with matching values
    private static boolean isSameTree(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        if (a.val != b.val) return false;
        return isSameTree(a.left, b.left) && isSameTree(a.right, b.right);
    }

    // Helper: Run and verify a single test case
    private static void runTest(String name, Integer[] input, Integer[] expected) {
        TreeNode root = buildTree(input);
        TreeNode expectedTree = buildTree(expected);
        TreeNode actualTree = invertTree(root);
        boolean pass = isSameTree(actualTree, expectedTree);
        System.out.println(name + " -> [" + (pass ? "PASS" : "FAIL") + "]");
    }

    // =========================================================================
    // TODO: Write your solution here
    // =========================================================================
    public static TreeNode invertTree(TreeNode root) {
        // Your code here
        if(root ==  null){
            return null;
        }
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);
        invertTree(root.right);
        return root;
    }

    public static void main(String[] args) {
        // Example 1: [4,2,7,1,3,6,9] -> Expected: [4,7,2,9,6,3,1]
        runTest("Test 1 (Standard tree)",
                new Integer[]{4, 2, 7, 1, 3, 6, 9},
                new Integer[]{4, 7, 2, 9, 6, 3, 1});

        // Example 2: [2,1,3] -> Expected: [2,3,1]
        runTest("Test 2 (Small 3-node tree)",
                new Integer[]{2, 1, 3},
                new Integer[]{2, 3, 1});

        // Example 3: Empty tree -> Expected: []
        runTest("Test 3 (Empty tree)",
                new Integer[]{},
                new Integer[]{});

        // Edge Case 1: Single node -> Expected: [1]
        runTest("Test 4 (Single node)",
                new Integer[]{1},
                new Integer[]{1});

        // Edge Case 2: Unbalanced / skewed tree [1,2,null,3] -> Expected: [1,null,2,null,3]
        runTest("Test 5 (Left-skewed tree)",
                new Integer[]{1, 2, null, 3},
                new Integer[]{1, null, 2, null, 3});
    }
}