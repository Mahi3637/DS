import java.util.LinkedList;
import java.util.Queue;

public class LC700 {

    // LeetCode 700: Search in a Binary Search Tree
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

    // Helper: Check if two binary trees are structurally identical with matching values
    private static boolean isSameTree(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        if (a.val != b.val) return false;
        return isSameTree(a.left, b.left) && isSameTree(a.right, b.right);
    }

    // Helper: Run and verify a single test case
    private static void runTest(String name, Integer[] input, int val, Integer[] expected) {
        TreeNode root = buildTree(input);
        TreeNode expectedTree = buildTree(expected);
        TreeNode actualTree = searchBST(root, val);
        boolean pass = isSameTree(actualTree, expectedTree);
        System.out.println(name + " (val=" + val + ") -> [" + (pass ? "PASS" : "FAIL") + "]");
    }

    // =========================================================================
    // TODO: Write your solution here
    // Return the subtree rooted at the node with value == val, or null if not found.
    // =========================================================================
    public static TreeNode searchBST(TreeNode root, int val) {
        // Your code here
        if(root == null){
            return null;
        }
        if(val<root.val){
          return  searchBST(root.left, val);
        }
        if(val>root.val){
           return searchBST(root.right, val);
        }
        return null;
    }

    public static void main(String[] args) {
        Integer[] tree = {4, 2, 7, 1, 3};

        // Example 1: found subtree [2, 1, 3]
        runTest("Test 1 (Found left subtree)", tree, 2, new Integer[]{2, 1, 3});

        // Example 2: not found -> null
        runTest("Test 2 (Value not in BST)", tree, 5, new Integer[]{});

        // Edge Case 1: search for root
        runTest("Test 3 (Target is root)", tree, 4, tree);

        // Edge Case 2: search for leaf
        runTest("Test 4 (Target is leaf)", tree, 3, new Integer[]{3});

        // Edge Case 3: empty tree
        runTest("Test 5 (Empty tree)", new Integer[]{}, 1, new Integer[]{});
    }
}