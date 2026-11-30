public class LC2073_TimeNeededToBuyTickets {

    /**
     * Represents a person standing in the ticket queue along with their position and remaining tickets.
     */
    static class TicketBuyer {
        final int index;
        int ticketsLeft;

        TicketBuyer(int index, int ticketsLeft) {
            this.index = index;
            this.ticketsLeft = ticketsLeft;
        }
    }

    /**
     * Manual circular array-backed FIFO queue for TicketBuyer entries.
     */
    static class TicketQueue {
        private final TicketBuyer[] data;
        private final int capacity;
        private int front;
        private int rear;
        private int count;

        TicketQueue(int capacity) {
            this.capacity = capacity;
            this.data = new TicketBuyer[capacity];
            this.front = 0;
            this.rear = 0;
            this.count = 0;
        }

        void enqueue(TicketBuyer buyer) {
            data[rear] = buyer;
            rear = (rear + 1) % capacity;
            count = count + 1;
        }

        TicketBuyer dequeue() {
            TicketBuyer removed = data[front];
            data[front] = null;
            front = (front + 1) % capacity;
            count = count - 1;
            return removed;
        }

        TicketBuyer peekFront() {
            return data[front];
        }

        boolean isEmpty() {
            return count == 0;
        }

        int size() {
            return count;
        }
    }

    static class Solution {
        public int timeRequiredToBuy(int[] tickets, int k) {
            // TODO: Implement your solution here
            int n = tickets.length;
            int [] rem = new int [n];
            if(n == 0){
                return 0;
            }
            for (int i = 0; i<n ; i++){
                rem[i] = tickets[i];
            }

            int rear = 0; 
            int front = 0;
            int size = 0;
            int count = 0;

            for(int j = 0; j<n; j++){
                int [] line = new int [n];
                line [ rear] = j;
                rear = rear+1 % n;
                rear ++;
                size++;
            }
            while(size>0){
                
                int [] line = new int [n];
                int time = 0;
                int per = line[front];
                front = front +1 % n;
                front++;
                size--;
                rem[per] --;
                time ++;
            }
            return timeRequiredToBuy(tickets, k);
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] test1Tickets = {2, 3, 2};
        int test1K = 2;
        System.out.println("Test 1 output: " + solution.timeRequiredToBuy(test1Tickets, test1K));
        System.out.println("Test 1 expected: 6");

        int[] test2Tickets = {5, 1, 1, 1};
        int test2K = 0;
        System.out.println("Test 2 output: " + solution.timeRequiredToBuy(test2Tickets, test2K));
        System.out.println("Test 2 expected: 8");
    }
}