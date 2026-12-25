import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LC103 {

    // LeetCode 103: Binary Tree Zigzag Level Order Traversal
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
    private static void runTest(String name, Integer[] input, List<List<Integer>> expected) {
        TreeNode root = buildTree(input);
        List<List<Integer>> actual = zigzagLevelOrder(root);
        boolean pass = expected.equals(actual);
        System.out.println(name + " -> Expected: " + expected + ", Got: " + actual + " [" + (pass ? "PASS" : "FAIL") + "]");
    }

    // =========================================================================
    // TODO: Write your solution here
    // Return node values grouped level by level, alternating direction:
    // left-to-right, then right-to-left, and so on.
    // =========================================================================
    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        boolean leftToRight = true;

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();
                level.add(current.val);

                if (current.left != null) {
                    queue.add(current.left);
                }
                if (current.right != null) {
                    queue.add(current.right);
                }
            }

            if (!leftToRight) {
                Collections.reverse(level);
            }
            result.add(level);
            leftToRight = !leftToRight;
        }

        return result;
    }

    public static void main(String[] args) {
        // Example 1: [3,9,20,null,null,15,7] -> Expected: [[3], [20, 9], [15, 7]]
        runTest("Test 1 (Standard tree)",
                new Integer[]{3, 9, 20, null, null, 15, 7},
                Arrays.asList(
                        Collections.singletonList(3),
                        Arrays.asList(20, 9),
                        Arrays.asList(15, 7)
                ));

        // Example 2: [1] -> Expected: [[1]]
        runTest("Test 2 (Single node)",
                new Integer[]{1},
                Collections.singletonList(Collections.singletonList(1)));

        // Example 3: [] -> Expected: []
        runTest("Test 3 (Empty tree)",
                new Integer[]{},
                new ArrayList<>());

        // Edge Case 1: 4-level complete tree
        runTest("Test 4 (Full 3-level tree)",
                new Integer[]{1, 2, 3, 4, 5, 6, 7},
                Arrays.asList(
                        Collections.singletonList(1),
                        Arrays.asList(3, 2),
                        Arrays.asList(4, 5, 6, 7)
                ));

        // Edge Case 2: Unbalanced tree
        runTest("Test 5 (Unbalanced tree)",
                new Integer[]{1, 2, 3, 4, null, null, 5},
                Arrays.asList(
                        Collections.singletonList(1),
                        Arrays.asList(3, 2),
                        Arrays.asList(4, 5)
                ));
    }
}