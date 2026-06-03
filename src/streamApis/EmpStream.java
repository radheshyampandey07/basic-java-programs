package streamApis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmpStream {

	public static void main(String[] args) {

		List<Emp> empList = new ArrayList<>();

		empList.add(new Emp(1L, "Radhe", 25, 50000));
		empList.add(new Emp(2L, "Shyam", 28, 55000));
		empList.add(new Emp(3L, "Aman", 30, 51000));
		empList.add(new Emp(4L, "Kiran", 26, 51000));
		empList.add(new Emp(5L, "Deepa", 27, 51000));
		empList.add(new Emp(7L, "Sunita", 29, 55000));
		empList.add(new Emp(8L, "Vikram", 35, 70000));

		Map<Double, List<String>> groupBySalary = empList.stream().collect(Collectors.groupingBy(emp -> emp.salary,
				LinkedHashMap::new, Collectors.mapping(emp -> emp.empname, Collectors.toList())));
		System.out.println("groupBySalary : " + groupBySalary);
		System.out.println("---------------------------------------------------------------------------------------");

		List<Emp> sortedByName = empList.stream().sorted((e1, e2) -> e1.getEmpname().compareTo(e2.getEmpname())).limit(2)
				.toList();
		System.out.println("sortedByName : " + sortedByName);
		System.out.println("---------------------------------------------------------------------------------------");

		 List<Integer> list = empList.stream().sorted(Comparator.comparingInt(Emp::getAge))
				.map(Emp::getAge)
				.toList();
		System.out.println("sortedByAge : " + list);

	}

}
