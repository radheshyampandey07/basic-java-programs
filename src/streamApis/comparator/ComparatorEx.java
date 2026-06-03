package streamApis.comparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.List;

public class ComparatorEx {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Radhe", "Shyam", "Krishna", "Radhe", "Govind", "Mohan", "Mohan", "Radha",
				"Ankita");

		List<String> naturalOrder = names.stream().sorted(Comparator.naturalOrder()).toList();

		System.out.println("naturalOrder : " + naturalOrder);

		LinkedHashMap<String, Long> collectByCounting = names.stream()
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

		System.out.println("collect : " + collectByCounting);

		List<String> reverseOrder = names.stream().sorted(Comparator.reverseOrder()).toList();

		System.out.println("reverseOrder : " + reverseOrder);

	}

}
