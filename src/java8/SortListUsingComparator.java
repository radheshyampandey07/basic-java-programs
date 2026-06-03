package java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Students {
	int id;
	String name;

	public Students(int a, String b) {
		this.id = a;
		name = b;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String toString() {
		return id + " " + name;
	}
}

public class SortListUsingComparator {

	public static void main(String[] args) {
		Students s1 = new Students(1, "Radhe");
		Students s2 = new Students(2, "Gyan");
		Students s3 = new Students(3, "Radhe");
		Students s4 = new Students(4, "Gyan");
		Students s5 = new Students(5, "Akash");
		Students s6 = new Students(6, "Gyan");
		Students s7 = new Students(7, "Akash");

		List<Students> list = new ArrayList<>();
		list.add(s7);
		list.add(s2);
		list.add(s6);
		list.add(s4);
		list.add(s1);
		list.add(s3);
		list.add(s5);

		System.out.println("Original List : " + list);
		System.out.println();

		System.out.println("\nSorted List using comparator");
		Collections.sort(list, (a, b) -> b.id - a.id);
		System.out.println("sorted list using id : " + list);
		Collections.sort(list, (a, b) -> b.name.compareTo(a.name));
		System.out.println("sorted list using name : " + list);
		
		// grouping of student

		Map<String, List<Students>> collect = list.stream().collect(Collectors.groupingBy(Students::getName));
		System.out.println(collect);
	}

}
