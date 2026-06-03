package streamApis;

import java.util.Arrays;
import java.util.List;

public class SkipElements {

	public static void main(String[] args) {

		List<Integer> nums = Arrays.asList(23, 12, 12, 2, 3, 5, 5, 78);
		int startIndex = 2, endIndex = 8;
		// even if the list do not have the remaining numbers then it will fetch all the remaining values
		List<Integer> sliceOfList = nums.stream().skip(startIndex).limit(endIndex - startIndex + 1).toList();

		System.out.println(sliceOfList);
	}

}
