import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LC113 {

    // LeetCode 113: Path Sum II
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

    // Helper: Normalize list of paths (order-independent comparison)
    private static List<List<Integer>> normalizePaths(List<List<Integer>> paths) {
        List<List<Integer>> copy = new ArrayList<>();
        if (paths == null) return copy;
        for (List<Integer> p : paths) {
            copy.add(new ArrayList<>(p));
        }
        copy.sort((a, b) -> {
            int n = Math.min(a.size(), b.size());
            for (int i = 0; i < n; i++) {
                int cmp = Integer.compare(a.get(i), b.get(i));
                if (cmp != 0) return cmp;
            }
            return Integer.compare(a.size(), b.size());
        });
        return copy;
    }

    // Helper: Run and verify a single test case
    private static void runTest(String name, Integer[] input, int targetSum, List<List<Integer>> expected) {
        TreeNode root = buildTree(input);
        List<List<Integer>> actual = pathSum(root, targetSum);
        boolean pass = normalizePaths(expected).equals(normalizePaths(actual));
        System.out.println(name + " (target=" + targetSum + ") -> Expected: "
                + expected + ", Got: " + actual + " [" + (pass ? "PASS" : "FAIL") + "]");
    }

    // =========================================================================
    // TODO: Write your solution here
    // Return all root-to-leaf paths where node values sum to targetSum.
    // =========================================================================
    public static List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        // Your code here
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        Integer[] exampleTree = {5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1};

        runTest("Test 1 (Standard matches)", exampleTree, 22, Arrays.asList(
                Arrays.asList(5, 4, 11, 2),
                Arrays.asList(5, 8, 4, 5)
        ));
        runTest("Test 2 (No matching paths)", new Integer[]{1, 2, 3}, 5, Collections.emptyList());
        runTest("Test 3 (Empty tree)", new Integer[]{}, 0, Collections.emptyList());
        runTest("Test 4 (Single node match)", new Integer[]{9}, 9,
                Collections.singletonList(Collections.singletonList(9)));
    }
}