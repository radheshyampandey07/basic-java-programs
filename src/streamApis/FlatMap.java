package streamApis;

import java.util.Arrays;
import java.util.Collection;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlatMap {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("radhe", "shyam", "pandey");
		List<Integer> age = Arrays.asList(23, 22, 90);

		List<String> uppercase = names.stream().map(String::toUpperCase).toList();

		System.out.println(uppercase);
		List<Object> flatList = Stream.of(names, age)
				.flatMap(Collection::stream)
				.collect(Collectors.toList());

		System.out.println(flatList);

	}

}
