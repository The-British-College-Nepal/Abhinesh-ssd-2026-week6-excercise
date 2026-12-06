package collections;

import java.util.Stack;

/**
 * A simple number sorter based on the use of two stacks.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class NumberSorter {

    /**
     * Sorts the given array of integers into order, then outputs to the console.
     *
     * @param numbers   the numbers to be sorted and output.
     * @param ascending a flag that indicates whether to sort into ascending (true)
     *                  or descending (false) order.
     */
    public void sort(int[] numbers, boolean ascending) {
        Stack<Integer> srcStack = new Stack<>();
        Stack<Integer> destStack = new Stack<>();

        for (int n : numbers) {
            srcStack.push(n);
        }

        while (!srcStack.isEmpty()) {
            int next = srcStack.pop();
            while (!destStack.isEmpty()
                    && ((ascending && destStack.peek() > next)
                    || (!ascending && destStack.peek() < next))) {
                srcStack.push(destStack.pop());
            }
            destStack.push(next);
        }

        StringBuilder output = new StringBuilder("Sorted: ");
        for (int i = 0; i < destStack.size(); i++) {
            if (i > 0) {
                output.append(" ");
            }
            output.append(destStack.get(i));
        }
        System.out.println(output);
    }
}