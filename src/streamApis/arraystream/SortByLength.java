package streamApis.arraystream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SortByLength {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Radhe", "Shyam", "Krishna", "Radhe", "Govind", "Hari", "Mohan", "Radha");

		List<String> collect = names.stream().sorted(Comparator.comparing(String::length).reversed()).toList();

		System.out.println(collect);

		System.out.println("collect string with their length");
		Map<String, Integer> stringWithLength = names.stream()
				.collect(Collectors.toMap(name -> name, String::length, (v1, v2) -> v1));
		System.out.println(stringWithLength);

		Map<Integer, List<String>> collect2 = names.stream().collect(Collectors.groupingBy(n -> n.length()));

		System.out.println("group by length : "+collect2);
	}
}
