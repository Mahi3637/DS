public class finalPrice {

    /**
     * Represents an item from the input prices array along with its original index.
     */
    static class PriceEntry {
        final int index;
        final int price;

        PriceEntry(int index, int price) {
            this.index = index;
            this.price = price;
        }
    }

    /**
     * Manual array-backed stack for monotonic stack operations.
     */
    static class MonotonicPriceStack {
        private final PriceEntry[] data;
        private int top;

        MonotonicPriceStack(int capacity) {
            this.data = new PriceEntry[capacity];
            this.top = -1;
        }

        void push(PriceEntry entry) {
            top = top + 1;
            data[top] = entry;
        }

        PriceEntry pop() {
            PriceEntry popped = data[top];
            data[top] = null;
            top = top - 1;
            return popped;
        }

        PriceEntry peek() {
            return data[top];
        }

        boolean isEmpty() {
            return top == -1;
        }

        int size() {
            return top + 1;
        }
    }

    static class Solution {
        public int[] finalPrices(int[] prices) {
            int n = prices.length;
            int[] result = new int[n];

            for (int i = 0; i < n; i++) {
                result[i] = prices[i];
            }

            MonotonicPriceStack stack = new MonotonicPriceStack(n);

            for (int i = 0; i < n; i++) {
                int currentPrice = prices[i];

                while (!stack.isEmpty() && stack.peek().price >= currentPrice) {
                    PriceEntry previous = stack.pop();
                    result[previous.index] = previous.price - currentPrice;
                }

                stack.push(new PriceEntry(i, currentPrice));
            }

            return result;
        }
    }

    private static String formatArray(int[] values) {
        String output = "[";
        for (int i = 0; i < values.length; i++) {
            output = output + values[i];
            if (i < values.length - 1) {
                output = output + ", ";
            }
        }
        output = output + "]";
        return output;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] test1 = {8, 4, 6, 2, 3};
        System.out.println("Test 1 output: " + formatArray(solution.finalPrices(test1)));
        System.out.println("Test 1 expected: [4, 2, 4, 2, 3]");

        int[] test2 = {1, 2, 3, 4, 5};
        System.out.println("Test 2 output: " + formatArray(solution.finalPrices(test2)));
        System.out.println("Test 2 expected: [1, 2, 3, 4, 5]");

        int[] test3 = {10, 1, 1, 6};
        System.out.println("Test 3 output: " + formatArray(solution.finalPrices(test3)));
        System.out.println("Test 3 expected: [9, 0, 1, 6]");
    }
}