package streamApis.stringstream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LongestWord {

	public static void main(String[] args) {

		String sentence = "Java stream is very powerful";

		String longest = Arrays.stream(sentence.split(" ")).max(Comparator.comparingInt(String::length)).orElse("");
		System.out.println(longest); // powerful

		List<String> sortedlist = Arrays.stream(sentence.split(" "))
				.sorted(Comparator.comparingInt(String::length).reversed()).toList();
		System.out.println("sortedlist : " + sortedlist);

		List<String> secLetterSorting = Arrays.stream(sentence.split(" "))
				.sorted(Comparator.comparing(word -> word.length() > 1 ? word.charAt(1) : Character.MIN_VALUE)).toList();
		System.out.println("secLetterSorting : " + secLetterSorting);
	}

}
