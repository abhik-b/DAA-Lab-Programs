import java.util.ArrayList;
import java.util.List;

public class SubsetSum {

    static void findSubsets(
            int[] numbers, int target, int index, int currentSum,
            List<Integer> currentSubset, List<List<Integer>> solutions) {
        if (currentSum == target) {
            solutions.add(new ArrayList<>(currentSubset));
            return;
        }
        if (index == numbers.length) {
            return;
        }

        if (currentSum + numbers[index] <= target) {
            currentSubset.add(numbers[index]);
            findSubsets(numbers, target, index + 1,
                    currentSum + numbers[index], currentSubset, solutions);
            currentSubset.remove(currentSubset.size() - 1);
        }

        findSubsets(numbers, target, index + 1,
                currentSum, currentSubset, solutions);
    }

    static void printSubsetsForTarget(int[] numbers, int target) {
        List<List<Integer>> solutions = new ArrayList<>();
        findSubsets(numbers, target, 0, 0, new ArrayList<>(), solutions);

        if (solutions.isEmpty()) {
            System.out.println("No subset adds up to " + target + ".");
            return;
        }

        System.out.println("Subsets that add up to " + target + ":");
        for (List<Integer> subset : solutions) {
            System.out.println(subset);
        }
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 5, 6, 8};
        printSubsetsForTarget(numbers, 9);

        System.out.println("No-solution example:");
        printSubsetsForTarget(numbers, 4);
    }
}

/*
Dry run for S = {1, 2, 5, 6, 8}, target = 9:
1. Include 1 and 2. The remaining target is 6; include 6 to get {1, 2, 6}.
2. Backtrack and try the later values. Include 1 and 8 to get {1, 8}.
3. Continue checking other include/exclude choices; no other subset totals 9.

Solutions: {1, 2, 6} and {1, 8}
For target 4, no subset is found, so the program prints a no-solution message.
*/
