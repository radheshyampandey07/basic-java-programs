package arrays;

import java.util.HashSet;
import java.util.Set;

public class TwoSum {

	public static void main(String[] args) {

		int[] data = { 2, 3, 4, 5, 1, 0, 9, 11, 23, 8 };
		int findSum = 10;
		
		Set<Integer> seen = new HashSet<>();
		
		for (int num : data) {
            int complement = findSum - num;
            if (seen.contains(complement)) {
                System.out.println(num + " + " + complement + " = " + findSum);
            }
            seen.add(num);
        }
	}

}
