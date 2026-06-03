package streamApis.stringstream;

import java.util.*;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.*;

public class UniqueChar {

	public static void main(String[] args) {

		String input = "programmingisnoteasy";

		Stream<Character> map = input.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream().filter(s -> s.getValue() == 1).map(Map.Entry::getKey);

		map.forEach(c -> System.out.print(c + ", "));
		System.out.println();

		Long count = input.chars().filter(c -> (char) c == 'i').count();

		System.out.println("count of given character 'i' : " + count);

		
	}

}
